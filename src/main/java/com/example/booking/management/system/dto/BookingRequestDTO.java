package com.example.booking.management.system.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequestDTO {

    @NotBlank(message = "Customer name is required") //GlobalExceptionHandler collects that messag
    private String customerName;

    @NotBlank(message = "Slot date is required")
    private String slotDate;

    @NotBlank(message = "Slot time is required")
    private String slotTime;
}