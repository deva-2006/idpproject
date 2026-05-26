package com.example.booking.management.system.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingResponseDTO {

    private Long id;
    private String customerName;
    private String slotDate;
    private String slotTime;
    private String status;
    private LocalDateTime createdAt;
}