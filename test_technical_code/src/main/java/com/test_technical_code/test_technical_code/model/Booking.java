package com.test_technical_code.test_technical_code.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(indexes = {@Index(columnList = "startTime"), @Index(columnList = "endTime")})
public class Booking {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(nullable = false)
    private String bookedBy;
    @Column(nullable = false)
    private String date;
    @Column(nullable = false)
    private String time;
    private LocalDateTime startTime;  // local Asia/Jakarta
    private LocalDateTime endTime;
    @Column(nullable = false)
    private Integer people;
    @Column(nullable = false)
    private String contactInfo;
    @ManyToOne(fetch = FetchType.LAZY)
    private Room room;
}
