package com.hometutor.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:5173") // optional — SecurityConfig already handles CORS, but okay to have here
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @PostMapping
    public Booking createBooking(@RequestBody Booking booking,
                                 @RequestHeader(value = "Authorization", required = false) String authHeader) {
        System.out.println("Incoming /api/bookings POST; Authorization header: " + authHeader);
        booking.setCreatedAt(LocalDateTime.now());
        if (booking.getStatus() == null) booking.setStatus("PAID");
        return bookingRepository.save(booking);
    }

    @PutMapping("/{id}")
    public Booking updateBooking(@PathVariable Long id, @RequestBody Booking updated,
                                 @RequestHeader(value = "Authorization", required = false) String authHeader) {
        System.out.println("Incoming /api/bookings PUT; Authorization header: " + authHeader);
        return bookingRepository.findById(id).map(b -> {
            // Only update allowed fields: meetingLink, status, updatedAt (adjust as needed)
            if (updated.getMeetingLink() != null) b.setMeetingLink(updated.getMeetingLink());
            if (updated.getStatus() != null) b.setStatus(updated.getStatus());
            if (updated.getAmount() != 0) b.setAmount(updated.getAmount());
            b.setUpdatedAt(LocalDateTime.now());
            return bookingRepository.save(b);
        }).orElseGet(() -> {
            // If not found, you can either create or throw; here we'll set id on new entity if needed
            updated.setId(null); // ensure new id generated
            updated.setCreatedAt(LocalDateTime.now());
            return bookingRepository.save(updated);
        });
    }

    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}