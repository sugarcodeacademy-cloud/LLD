package LLD3.ParkingLot.controllers;

import LLD3.ParkingLot.models.*;
import LLD3.ParkingLot.services.TicketService;

public class TicketController {
    private final TicketService ticketService;


    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public Ticket generateTicket(ParkingLot parkingLot, Vehicle vehicle, Gate entryGate) {
        return ticketService.generateTicket(parkingLot, vehicle, entryGate);
    }

    public Bill generateBill(ParkingLot parkingLot,Ticket ticket, Gate exitGate){
        return ticketService.generateBill(parkingLot, ticket, exitGate);
    }

    public Payment processPayment(Bill bill){
        return null;
    }
}
/*
1.generateTicket
2.generateBill
3.processPayment
 */
