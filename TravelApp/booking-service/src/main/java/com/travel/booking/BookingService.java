package com.travel.booking;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RestTemplate restTemplate;

    @Value("${fare.service.url}")
    private String fareServiceUrl;

    public BookingService(BookingRepository bookingRepository, RestTemplate restTemplate) {
        this.bookingRepository = bookingRepository;
        this.restTemplate = restTemplate;
    }

    public Booking createBooking(Booking booking) {
        FareRequest fareRequest = new FareRequest(booking.getCabType(), booking.getDistance());

        // Call the Fare Service over REST to calculate the fare
        FareResponse fareResponse = restTemplate.postForObject(
                fareServiceUrl + "/fare/calculate",
                fareRequest,
                FareResponse.class
        );

        booking.setFare(fareResponse != null ? fareResponse.getFare() : 0);
        booking.setStatus("CONFIRMED");

        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
    }
}
