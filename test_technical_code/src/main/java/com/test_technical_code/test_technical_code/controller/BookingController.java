package com.test_technical_code.test_technical_code.controller;


import com.test_technical_code.test_technical_code.model.Booking;
import com.test_technical_code.test_technical_code.model.Room;
import com.test_technical_code.test_technical_code.model.dto.BookingRequest;
import com.test_technical_code.test_technical_code.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class BookingController {
    private final BookingService bookingService;

    @Autowired
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/rooms")
    public List<Room> rooms() {
        return bookingService.rooms();

    }

    @GetMapping("/bookings/today")
    public List<Booking> todayBookings() {
        return bookingService.allToday();
    }

    @PostMapping("/bookings")
    public ResponseEntity<?> book(@RequestBody BookingRequest bookingRequest) {
        Map<String, Object> res = bookingService.createBooking(bookingRequest);
        if (res.get("status").equals("BOOKED")) {
            return ResponseEntity.ok(res.get("booking"));
        } else {
            return ResponseEntity.status(409).body(res.get("suggestions"));
        }
    }
}
