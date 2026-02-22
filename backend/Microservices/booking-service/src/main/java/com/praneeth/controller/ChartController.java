package com.praneeth.controller;

import com.praneeth.dto.SalonDTO;
import com.praneeth.dto.UserDTO;
import com.praneeth.model.Booking;
import com.praneeth.service.BookingService;
import com.praneeth.service.client.SalonFeignClient;
import com.praneeth.service.impl.BookingChartServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings/chart")
public class ChartController {
    private final BookingChartServiceImpl bookingChartService;
    private final BookingService bookingService;
    private final SalonFeignClient salonService;

    public ChartController(BookingChartServiceImpl bookingChartService, BookingService bookingService, SalonFeignClient salonService) {
        this.bookingChartService = bookingChartService;
        this.bookingService = bookingService;
        this.salonService = salonService;
    }

    @GetMapping("/earnings")
    public ResponseEntity<List<Map<String, Object>>> getEarningsChartData(
            @RequestHeader("Authorization") String jwt) throws Exception {

//        UserDTO user = userService.getUserFromJwtToken(jwt).getBody();

        SalonDTO salon = salonService.getSalonByOwnerId(jwt).getBody();
        List<Booking> bookings = bookingService.getBookingBySalon(salon.getId());

        // Generate chart data
        List<Map<String, Object>> chartData = bookingChartService
                .generateEarningsChartData(bookings);

        return ResponseEntity.ok(chartData);
    }

    @GetMapping("/bookings")
    public ResponseEntity<List<Map<String, Object>>> getBookingsChartData(
            @RequestHeader("Authorization") String jwt) throws Exception {

        SalonDTO salon = salonService.getSalonByOwnerId(jwt).getBody();
        List<Booking> bookings = bookingService.getBookingBySalon(salon.getId());

        // Generate chart data
        List<Map<String, Object>> chartData = bookingChartService.generateBookingCountChartData(bookings);
        return ResponseEntity.ok(chartData);
    }

}
