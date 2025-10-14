package com.test_technical_code.test_technical_code.repository;

import com.test_technical_code.test_technical_code.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoomRepository extends JpaRepository<Room, Long> {
    Optional<Room> findByName(String name);
}
