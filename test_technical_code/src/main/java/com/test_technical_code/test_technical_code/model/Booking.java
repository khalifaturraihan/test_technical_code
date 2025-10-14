package com.test_technical_code.test_technical_code.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
    private LocalDateTime startTime;  // local Asia/Jakarta
    private LocalDateTime endTime;
    @Column(nullable = false)
    private Integer people;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Room room;
}
