package com.test_technical_code.test_technical_code.service;


import com.test_technical_code.test_technical_code.model.Booking;
import com.test_technical_code.test_technical_code.model.Room;
import com.test_technical_code.test_technical_code.model.dto.BookingRequest;
import com.test_technical_code.test_technical_code.repository.BookingRepository;
import com.test_technical_code.test_technical_code.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    public Map<String, Object> createBooking(BookingRequest bookingRequest) {

        LocalDateTime startTime = bookingRequest.getStartTime();
        LocalDateTime endTime = startTime.plusMinutes(bookingRequest.getDurationMinutes());

        LocalTime businessStart = LocalTime.of(7, 0);
        LocalTime businessEnd = LocalTime.of(16, 30);

        if (startTime.toLocalTime().isBefore(businessStart) || endTime.toLocalTime().isAfter(businessEnd)) {
            throw new IllegalArgumentException("Booking time must be within business hours (07:00 - 16:30)");
        }

        List<Room> candidateRooms = roomRepository.findAll().stream()
                .filter(room -> room.getCapacity() >= bookingRequest.getPeople()).sorted(Comparator.comparing(Room::getCapacity))
                .toList();

        DateTimeFormatter DF = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter TF = DateTimeFormatter.ofPattern("HH:mm");

        for (Room room : candidateRooms) {
            if (isFree(room, startTime, endTime)) {
                Booking booking = Booking.builder()
                        .bookedBy(bookingRequest.getName())
                        .room(room)
                        .startTime(startTime)
                        .endTime(endTime)
                        .people(bookingRequest.getPeople())
                        .build();
                bookingRepository.save(booking);
                return Map.of(
                        "status", "BOOKED", "booking", booking
                );
            }
        }

        List<Map<String,Object>> suggestions = new ArrayList<>();
        LocalDateTime ptr = startTime;
        for (int i = 0; i<48; i++) {
            LocalDateTime s = ptr;
            LocalDateTime e = s.plusMinutes(bookingRequest.getDurationMinutes());
            if (e.toLocalTime().isAfter(businessEnd)) {
                break;
            }
            if (s.toLocalTime().isBefore(businessStart) || e.toLocalTime().isAfter(businessEnd)) {
                ptr = ptr.plusMinutes(30);
                continue;
            }
            for (Room room : candidateRooms) {
                if (isFree(room, s, e)) {
                    suggestions.add(Map.of(
                            "room", room,
                            "startTime", s,
                            "endTime", e
                    ));
                    if (suggestions.size() >= 3) {
                        return Map.of(
                                "status", "FULLY BOOKED",
                                "suggestions", suggestions
                        );
                    }
                    break;
                }
            }
            if (suggestions.size() >= 3) break;
            ptr = ptr.plusMinutes(30);
        }
        return Map.of("status", "FULLY BOOKED", "suggestions", suggestions);
    }

    public boolean isFree(Room room, LocalDateTime startTime, LocalDateTime endTime) {
        return bookingRepository.findByRoomAndEndTimeGreaterThanAndStartTimeLessThan(room, startTime, endTime).isEmpty();
    }

    private LocalDateTime roundTo15(LocalDateTime dt) {
        int minute = dt.getMinute();
        int mod = minute % 15;
        if (mod == 0) return dt;
        if (mod < 8) {
            return dt.minusMinutes(mod);
        } else {
            return dt.plusMinutes(15 - mod);
        }
    }

    public List<Booking> allToday() {
        LocalDate today = LocalDate.now();
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(23, 59, 59);
        return bookingRepository.findByStartTimeBetween(startOfDay, endOfDay);
    }

    public List<Room> rooms() {
        return roomRepository.findAll();
    }

}
