package com.praneeth.service;

import com.praneeth.domain.BookingStatus;
import com.praneeth.dto.BookingRequest;
import com.praneeth.dto.SalonDTO;
import com.praneeth.dto.ServiceDTO;
import com.praneeth.dto.UserDTO;
import com.praneeth.model.Booking;
import com.praneeth.model.PaymentOrder;
import com.praneeth.model.SalonReport;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface BookingService {

    Booking createBooking(BookingRequest booking, SalonDTO salonDTO,
                          UserDTO userDTO,
                          Set<ServiceDTO> serviceDTOS) throws Exception;

    List<Booking> getBookingsByCustomer(Long customerId);
    List<Booking> getBookingBySalon(Long salonId);

    Booking getBookingById(Long id) throws Exception;

    Booking updateBooking(Long bookingId, BookingStatus status) throws Exception;
    List<Booking> getBookingByDate(LocalDate date, Long salonId);

    SalonReport getSalonReport(Long salonId);

    Booking bookingSuccess(PaymentOrder paymentOrder) throws Exception;


}
