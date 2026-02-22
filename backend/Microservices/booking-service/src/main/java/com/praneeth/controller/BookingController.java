package com.praneeth.controller;

import com.praneeth.domain.BookingStatus;
import com.praneeth.domain.PaymentMethod;
import com.praneeth.dto.*;
import com.praneeth.mapper.BookingMapper;
import com.praneeth.model.Booking;
import com.praneeth.model.SalonReport;
import com.praneeth.service.BookingService;
import com.praneeth.service.client.PaymentFeignClient;
import com.praneeth.service.client.SalonFeignClient;
import com.praneeth.service.client.ServiceOfferingFeignClient;
import com.praneeth.service.client.UserFeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final SalonFeignClient salonFeignClient;
    private final ServiceOfferingFeignClient serviceOfferingFeignClient;
    private final PaymentFeignClient paymentFeignClient;
    private final UserFeignClient userFeignClient;

    public BookingController(BookingService bookingService,
                             SalonFeignClient salonFeignClient,
                             ServiceOfferingFeignClient serviceOfferingFeignClient,
                             PaymentFeignClient paymentFeignClient,
                             UserFeignClient userFeignClient) {
        this.bookingService = bookingService;
        this.salonFeignClient = salonFeignClient;
        this.serviceOfferingFeignClient = serviceOfferingFeignClient;
        this.paymentFeignClient = paymentFeignClient;
        this.userFeignClient = userFeignClient;
    }

    @PostMapping
    public ResponseEntity<PaymentLinkResponse> createBooking(
            @RequestParam Long salonId,
            @RequestParam PaymentMethod paymentMethod,
            @RequestBody BookingRequest bookingRequest,
            @RequestHeader("Authorization") String jwt
    ) throws Exception {

        // ✅ FIX 1: Salon details (public)
        SalonDTO salonDTO = salonFeignClient.getSalonById(salonId).getBody();

        // ✅ FIX 2: REAL CUSTOMER from JWT (not salon owner!)
        UserDTO userDTO = userFeignClient.getUserProfile(jwt).getBody();
        Long customerId = userDTO.getId();

        System.out.println("✅ CUSTOMER ID from JWT: " + customerId);

        Set<ServiceDTO> serviceDTOSet = serviceOfferingFeignClient.getServicesByIds(bookingRequest.getServiceIds()).getBody();

        if (serviceDTOSet == null || serviceDTOSet.isEmpty()) {
            throw new Exception("Service not Found");
        }

        // ✅ REAL customer for booking
        UserDTO user = new UserDTO();
        user.setId(customerId);

        Booking booking = bookingService.createBooking(bookingRequest, salonDTO, user, serviceDTOSet);

        Set<ServiceDTO> services = serviceOfferingFeignClient.getServicesByIds(booking.getServiceIds()).getBody();
        UserDTO customer = userFeignClient.getUserById(booking.getCustomerId()).getBody();
//        SalonDTO salon = salonFeignClient.getSalonById(booking.getSalonId()).getBody();


        BookingDTO bookingDTO = BookingMapper.toDTO(booking,services,salonDTO,customer);



        PaymentLinkResponse res = paymentFeignClient.createPaymentLink(bookingDTO, paymentMethod, jwt).getBody();

        System.out.println("✅ PAYMENT LINK: " + res.getPayment_link_url());
        return ResponseEntity.ok(res);
    }

    @GetMapping("/customer")
    public ResponseEntity<Set<BookingDTO>> getBookingsByCustomer(@RequestHeader("Authorization") String jwt) throws Exception {
        // ✅ CORRECT: Current user from JWT
        UserDTO userDTO = userFeignClient.getUserProfile(jwt).getBody();
        Long customerId = userDTO.getId();

        System.out.println("✅ Getting bookings for customer: " + customerId);
        List<Booking> bookings = bookingService.getBookingsByCustomer(customerId);
        return ResponseEntity.ok(getBookingDTOs(bookings));
    }

    @GetMapping("/salon")
    public ResponseEntity<Set<BookingDTO>> getBookingsBySalon(@RequestHeader("Authorization") String jwt) throws Exception {
        // ✅ CORRECT: Salon owner logic (unchanged)
        SalonDTO salonDTO = salonFeignClient.getSalonByOwnerId(jwt).getBody();
        List<Booking> bookings = bookingService.getBookingBySalon(salonDTO.getId());
        return ResponseEntity.ok(getBookingDTOs(bookings));
    }

    private Set<BookingDTO> getBookingDTOs(List<Booking> bookings) {
        return bookings.stream()
                .map(booking -> {
                    Set<ServiceDTO> services = serviceOfferingFeignClient.getServicesByIds(booking.getServiceIds()).getBody();
                    SalonDTO salon;
                    UserDTO user;

                    try {
                        salon = salonFeignClient.getSalonById(booking.getSalonId()).getBody();
                        user = userFeignClient.getUserById(booking.getCustomerId()).getBody();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }

                    return BookingMapper.toDTO(booking,services,salon,user);
                }).collect(Collectors.toSet());
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingDTO> getBookingsById(@PathVariable Long bookingId) throws Exception {
        Booking booking = bookingService.getBookingById(bookingId);
        Set<ServiceDTO> services = serviceOfferingFeignClient.getServicesByIds(booking.getServiceIds()).getBody();
        UserDTO customer = userFeignClient.getUserById(booking.getCustomerId()).getBody();
        SalonDTO salon = salonFeignClient.getSalonById(booking.getSalonId()).getBody();
        return ResponseEntity.ok(BookingMapper.toDTO(booking,services,salon,customer));
    }

    @PutMapping("/{bookingId}/status")
    public ResponseEntity<BookingDTO> updateBookingStatus(@PathVariable Long bookingId, @RequestParam BookingStatus status) throws Exception {
        Booking booking = bookingService.updateBooking(bookingId, status);
        Set<ServiceDTO> services = serviceOfferingFeignClient.getServicesByIds(booking.getServiceIds()).getBody();
        UserDTO customer = userFeignClient.getUserById(booking.getCustomerId()).getBody();
        SalonDTO salon = salonFeignClient.getSalonById(booking.getSalonId()).getBody();
        return ResponseEntity.ok(BookingMapper.toDTO(booking,services,salon,customer));
    }

    @GetMapping("/slots/salon/{salonId}/date/{date}")
    public ResponseEntity<List<BookingSlotDTO>> getBookedSlot(@PathVariable Long salonId, @RequestParam(required = false) LocalDate date) throws Exception {
        List<Booking> bookings = bookingService.getBookingByDate(date, salonId);
        List<BookingSlotDTO> slotDTOs = bookings.stream()
                .map(booking -> {
                    BookingSlotDTO slotDTO = new BookingSlotDTO();
                    slotDTO.setStartTime(booking.getStartTime());
                    slotDTO.setEndTime(booking.getEndTime());
                    return slotDTO;
                }).collect(Collectors.toList());
        return ResponseEntity.ok(slotDTOs);
    }

    @GetMapping("/report")
    public ResponseEntity<SalonReport> getSalonReport(@RequestHeader("Authorization") String jwt) throws Exception {
        SalonDTO salonDTO = salonFeignClient.getSalonByOwnerId(jwt).getBody();
        SalonReport report = bookingService.getSalonReport(salonDTO.getId());
        return ResponseEntity.ok(report);
    }
}
