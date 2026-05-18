package com.flightreservationsystem.demo.service;

import com.flightreservationsystem.demo.entity.Flight;
import com.flightreservationsystem.demo.entity.Ticket;
import com.flightreservationsystem.demo.entity.User;
import com.flightreservationsystem.demo.repository.FlightRepository;
import com.flightreservationsystem.demo.repository.TicketRepository;
import com.flightreservationsystem.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FlightRepository flightRepository;

    public Ticket bookTicket(Long userId, Long flightId) {

        User user = userRepository.findById(userId).get();

        Flight flight = flightRepository.findById(flightId).get();

        Ticket ticket = new Ticket();

        ticket.setUser(user);
        ticket.setFlight(flight);
        ticket.setBookingDate("2026-05-18");

        return ticketRepository.save(ticket);
    }
}
