package com.flightreservationsystem.demo.controller;

import com.flightreservationsystem.demo.entity.Ticket;
import com.flightreservationsystem.demo.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tickets")

public class TicketController {

    @Autowired
    private TicketService ticketService;

    @PostMapping("/book")
    public Ticket bookTicket(@RequestParam Long userId,
                             @RequestParam Long flightId) {

        return ticketService.bookTicket(userId, flightId);
    }
}
