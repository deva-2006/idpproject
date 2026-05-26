package com.example.booking.management.system.service;

import com.example.booking.management.system.dto.BookingRequestDTO;
import com.example.booking.management.system.dto.BookingResponseDTO;
import com.example.booking.management.system.entity.Booking;
import com.example.booking.management.system.exception.BookingNotFoundException;
import com.example.booking.management.system.exception.SlotAlreadyBookedException;
import com.example.booking.management.system.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    @Override
    public BookingResponseDTO createBooking(BookingRequestDTO request) {

        // Check double booking
        bookingRepository.findBySlotDateAndSlotTimeAndStatus(
                request.getSlotDate(), request.getSlotTime(), "CONFIRMED"
        ).ifPresent(b -> {
            throw new SlotAlreadyBookedException(
                    "Slot " + request.getSlotDate() + " at " + request.getSlotTime() + " is already booked."
            );
        });

        Booking booking = Booking.builder()
                .customerName(request.getCustomerName())
                .slotDate(request.getSlotDate())
                .slotTime(request.getSlotTime())
                .status("CONFIRMED")
                .createdAt(LocalDateTime.now())
                .build();

        Booking saved = bookingRepository.save(booking);
        return mapToResponse(saved);
    }

    @Override
    public List<BookingResponseDTO> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public BookingResponseDTO getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found with id: " + id));
        return mapToResponse(booking);
    }

    @Override
    public BookingResponseDTO cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found with id: " + id));

        if (booking.getStatus().equals("CANCELLED")) {
            throw new IllegalStateException("Booking is already cancelled.");
        }

        booking.setStatus("CANCELLED");
        Booking updated = bookingRepository.save(booking);
        return mapToResponse(updated);
    }

    private BookingResponseDTO mapToResponse(Booking booking) {
        return BookingResponseDTO.builder()
                .id(booking.getId())
                .customerName(booking.getCustomerName())
                .slotDate(booking.getSlotDate())
                .slotTime(booking.getSlotTime())
                .status(booking.getStatus())
                .createdAt(booking.getCreatedAt())
                .build();
    }
}