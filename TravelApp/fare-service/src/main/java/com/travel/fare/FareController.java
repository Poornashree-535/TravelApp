package com.travel.fare;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fare")
public class FareController {

    private final FareService fareService;

    public FareController(FareService fareService) {
        this.fareService = fareService;
    }

    @PostMapping("/calculate")
    public FareResponse calculate(@RequestBody FareRequest request) {
        double fare = fareService.calculateFare(request.getCabType(), request.getDistance());
        return new FareResponse(fare);
    }
}
