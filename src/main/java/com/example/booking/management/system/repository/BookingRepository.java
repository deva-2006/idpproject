package com.example.booking.management.system.repository;

import com.example.booking.management.system.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    Optional<Booking> findBySlotDateAndSlotTimeAndStatus(
            String slotDate, String slotTime, String status
    );
}