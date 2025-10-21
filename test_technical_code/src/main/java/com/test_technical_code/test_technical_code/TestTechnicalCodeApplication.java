package com.test_technical_code.test_technical_code;

import com.test_technical_code.test_technical_code.model.Booking;
import com.test_technical_code.test_technical_code.model.Room;
import com.test_technical_code.test_technical_code.repository.BookingRepository;
import com.test_technical_code.test_technical_code.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class TestTechnicalCodeApplication {

	public static void main(String[] args) {
		SpringApplication.run(TestTechnicalCodeApplication.class, args);
	}
	@Bean
	CommandLineRunner seed(RoomRepository roomRepository, BookingRepository bookingRepository) {
		return args -> {
			Room roomA = roomRepository.save(Room.builder()
					.name("A")
					.capacity(5)
					.build());

			Room roomB = roomRepository.save(Room.builder()
					.name("B")
					.capacity(10)
					.build());

			LocalDate today = LocalDate.now();

			bookingRepository.save(Booking.builder()
					.bookedBy("John")
					.room(roomA)
					.people(5)
					.startTime(today.atTime(7, 0))
					.endTime(today.atTime(9, 0))
					.build());

			bookingRepository.save(Booking.builder()
					.bookedBy("Doe")
					.room(roomA)
					.people(5)
					.startTime(today.atTime(9, 0))
					.endTime(today.atTime(10, 0))
					.build());

			bookingRepository.save(Booking.builder()
					.bookedBy("Mike")
					.room(roomB)
					.people(10)
					.startTime(today.atTime(8, 0))
					.endTime(today.atTime(10, 0))
					.build());

			bookingRepository.save(Booking.builder()
					.bookedBy("Clay")
					.room(roomB)
					.people(10)
					.startTime(today.atTime(10, 0))
					.endTime(today.atTime(11, 0))
					.build());
		};
	}

}
