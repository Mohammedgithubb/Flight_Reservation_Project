package com.flightreservationsystem.demo.controller;

import com.flightreservationsystem.demo.entity.Flight;
import com.flightreservationsystem.demo.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flights")

public class FlightController {

    @Autowired
    private FlightService flightService;

    @PostMapping
    public Flight addFlight(@RequestBody Flight flight) {
        return flightService.addFlight(flight);
    }

    @GetMapping
    public List<Flight> getFlights() {
        return flightService.getAllFlights();
    }
}
