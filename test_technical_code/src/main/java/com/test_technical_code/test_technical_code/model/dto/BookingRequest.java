package com.test_technical_code.test_technical_code.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingRequest {

    public String name;
    public LocalDateTime startTime;
    public Integer durationMinutes;
    public Integer people;


}
