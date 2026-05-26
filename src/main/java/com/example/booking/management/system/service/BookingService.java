package com.example.booking.management.system.service;

import com.example.booking.management.system.dto.BookingRequestDTO;
import com.example.booking.management.system.dto.BookingResponseDTO;
import java.util.List;

public interface BookingService {
    BookingResponseDTO createBooking(BookingRequestDTO request);
    List<BookingResponseDTO> getAllBookings();
    BookingResponseDTO getBookingById(Long id);
    BookingResponseDTO cancelBooking(Long id);
}