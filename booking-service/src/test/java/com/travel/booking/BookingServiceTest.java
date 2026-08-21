package com.travel.booking;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void testBookingFields() {
        Booking booking = new Booking();
        booking.setPassengerName("Ananya");
        booking.setFromLocation("NMIT");
        booking.setToLocation("Yelahanka");
        booking.setCabType("SEDAN");
        booking.setDistance(10);

        assertEquals("Ananya", booking.getPassengerName());
        assertEquals("NMIT", booking.getFromLocation());
        assertEquals("Yelahanka", booking.getToLocation());
        assertEquals("SEDAN", booking.getCabType());
        assertEquals(10, booking.getDistance());
    }

    @Test
    void testCreateBookingCallsFareServiceAndSaves() {
        ReflectionTestUtils.setField(bookingService, "fareServiceUrl", "http://localhost:8082");

        Booking booking = new Booking();
        booking.setPassengerName("Ananya");
        booking.setCabType("SEDAN");
        booking.setDistance(10);

        FareResponse fareResponse = new FareResponse();
        fareResponse.setFare(230);

        when(restTemplate.postForObject(anyString(), any(), eq(FareResponse.class)))
                .thenReturn(fareResponse);

        when(bookingRepository.save(any(Booking.class))).thenAnswer(invocation -> {
            Booking b = invocation.getArgument(0);
            b.setId(1L);
            return b;
        });

        Booking result = bookingService.createBooking(booking);

        assertEquals(230, result.getFare());
        assertEquals("CONFIRMED", result.getStatus());
        assertEquals(1L, result.getId());
    }
}
