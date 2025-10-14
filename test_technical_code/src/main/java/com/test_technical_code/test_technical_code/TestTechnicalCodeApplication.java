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
			Room a = roomRepository.save(Room.builder().name("A").capacity(5).build());
			Room b = roomRepository.save(Room.builder().name("B").capacity(10).build());

			LocalDate today = LocalDate.now();

			bookingRepository.save(Booking.builder()
					.bookedBy("John Doe").room(a).people(4)
					.startTime(today.atTime(7,0)).endTime(today.atTime(9,0))
					.build());

			bookingRepository.save(Booking.builder()
					.bookedBy("Jane Smith").room(a).people(3)
					.startTime(today.atTime(9,30)).endTime(today.atTime(10,30))
					.build());

			bookingRepository.save(Booking.builder()
					.bookedBy("Alice Johnson").room(b).people(8)
					.startTime(today.atTime(7,0)).endTime(today.atTime(8,0))
					.build());

			bookingRepository.save(Booking.builder()
					.bookedBy("Bob Brown").room(b).people(6)
					.startTime(today.atTime(8,30)).endTime(today.atTime(9,30))
					.build());
		};
	}

}
