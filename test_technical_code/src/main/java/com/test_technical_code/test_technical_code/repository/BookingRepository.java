package com.test_technical_code.test_technical_code.repository;

import com.test_technical_code.test_technical_code.model.Booking;
import com.test_technical_code.test_technical_code.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking>findByRoomAndEndTimeGreaterThanAndStartTimeLessThan(Room room, LocalDateTime startTime, LocalDateTime endTime);
    List<Booking> findByStartTimeBetween(LocalDateTime startTime, LocalDateTime endTime);

}
