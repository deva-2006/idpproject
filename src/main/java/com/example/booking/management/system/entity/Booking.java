package com.example.booking.management.system.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String customerName;

    @Column(nullable = false)
    private String slotDate;      // format: "2025-06-01"

    @Column(nullable = false)
    private String slotTime;      // format: "10:00"

    @Column(nullable = false)
    private String status;        // CONFIRMED, CANCELLED

    @Column(nullable = false)
    private LocalDateTime createdAt;
}