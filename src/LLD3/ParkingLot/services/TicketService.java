package LLD3.ParkingLot.services;

import LLD3.ParkingLot.models.*;
import LLD3.ParkingLot.strategies.feeCalculationStrategy.FeeCalculationStrategy;
import LLD3.ParkingLot.strategies.spotAllotmentStrategy.SpotAllotmentStrategy;

import java.util.UUID;

public class TicketService {
    public Ticket generateTicket(ParkingLot parkingLot, Vehicle vehicle,  Gate entryGate) {
        //step1 : Find an available spot using the allotment strategy

        SpotAllotmentStrategy spotAllotmentStrategy = parkingLot.getSpotAllotmentStrategy();
        ParkingSpot parkingSpot = spotAllotmentStrategy.findSpot(vehicle.getVehicleType(), parkingLot.getParkingFloorList());

        //step2: Assign the vehicle to the spot
        parkingSpot.assignVehicle(vehicle);

        //Step3: create a ticket object
        String ticketNumber = "TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Operator operator = entryGate.getOperator();

        Ticket ticket = new Ticket(
                System.nanoTime(),
                ticketNumber,
                vehicle,
                parkingSpot,
                entryGate,
                operator
        );

        System.out.println("Ticket generated: " + ticketNumber);
        System.out.println(" Vehicle: " + vehicle.getLicensePlate());
        System.out.println(" Spot: Floor " + parkingSpot.getParkingFloor().getFloorNumber() + "" +
                ", Spot " + parkingSpot.getSpotNumber());
        System.out.println();

        return ticket;
    }

    //EXIT : generateBill
    public Bill generateBill(ParkingLot parkingLot, Ticket ticket, Gate exitGate){
        //Step1:Calcute the fee using the fee calculation strategy
        FeeCalculationStrategy feeCalculationStrategy = parkingLot.getFeeCalculationStrategy();
        Double amount = feeCalculationStrategy.calculateFee(ticket);

        //Step2: Create a Bill Object
        Bill bill = new Bill(
                System.nanoTime(),
                ticket,
                exitGate,
                exitGate.getOperator(),
                amount
        );
        System.out.println("Bill generated: ");
        System.out.println(" Ticket: " + ticket.getTicketNumber());
        System.out.println(" Vehicle: " + ticket.getVehicle().getLicensePlate());
        System.out.println(" Amount: Rs. " + amount);
        System.out.println(" Status: " + bill.getBillStatus());
        System.out.println();
        return bill;

    }
}
