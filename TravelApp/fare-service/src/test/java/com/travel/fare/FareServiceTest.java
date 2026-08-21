package com.travel.fare;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class FareServiceTest {

    private final FareService fareService = new FareService();

    @Test
    void testSedanFare() {
        double fare = fareService.calculateFare("SEDAN", 10);
        assertEquals(230, fare);
    }

    @Test
    void testMiniFare() {
        double fare = fareService.calculateFare("MINI", 10);
        assertEquals(150, fare);
    }

    @Test
    void testSuvFare() {
        double fare = fareService.calculateFare("SUV", 10);
        assertEquals(300, fare);
    }

    @Test
    void testCaseInsensitiveCabType() {
        double fare = fareService.calculateFare("sedan", 10);
        assertEquals(230, fare);
    }

    @Test
    void testUnknownCabTypeThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> fareService.calculateFare("LIMO", 10));
    }
}
