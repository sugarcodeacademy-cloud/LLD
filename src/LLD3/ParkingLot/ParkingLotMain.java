package LLD3.ParkingLot;

import LLD3.ParkingLot.controllers.TicketController;
import LLD3.ParkingLot.exceptions.InvalidParkingLotException;
import LLD3.ParkingLot.models.*;
import LLD3.ParkingLot.models.EnumTypes.GateType;
import LLD3.ParkingLot.models.EnumTypes.VehicleType;
import LLD3.ParkingLot.services.TicketService;
import LLD3.ParkingLot.strategies.feeCalculationStrategy.FlatFeeCalculationStrategy;
import LLD3.ParkingLot.strategies.feeCalculationStrategy.HourlyFeeCalculationStrategy;
import LLD3.ParkingLot.strategies.spotAllotmentStrategy.NearestFirstSpotAllotmentStrategy;

import java.util.List;

public class ParkingLotMain {
    public static void main(String[] args) throws InvalidParkingLotException {
        //SETUP COMPONENTS

        //1.create parking floors with spots
        ParkingFloor floor1 = new ParkingFloor(1L, 1, 5);
        floor1.addParkingSpot(new ParkingSpot(101L, 1, VehicleType.FOUR_WHEELER));
        floor1.addParkingSpot(new ParkingSpot(102L, 2, VehicleType.FOUR_WHEELER));
        floor1.addParkingSpot(new ParkingSpot(103L, 3, VehicleType.TWO_WHEELER));
        floor1.addParkingSpot(new ParkingSpot(104L, 4, VehicleType.LARGE));
        floor1.addParkingSpot(new ParkingSpot(105L, 5, VehicleType.FOUR_WHEELER));

        ParkingFloor floor2 = new ParkingFloor(2L, 2, 4);
        floor2.addParkingSpot(new ParkingSpot(201L, 1, VehicleType.FOUR_WHEELER));
        floor2.addParkingSpot(new ParkingSpot(202L, 2, VehicleType.FOUR_WHEELER));
        floor2.addParkingSpot(new ParkingSpot(203L, 3, VehicleType.LARGE));
        floor2.addParkingSpot(new ParkingSpot(204L, 4, VehicleType.LARGE));

        //2.create operators
        Operator op1 = new Operator(1L, "EMP001", "Alex");
        Operator op2 = new Operator(2L, "EMP002", "John");

        //2.Create Gates
        Gate entryGate = new Gate(1L,1, GateType.ENTRY,op1);
        Gate exitGate = new Gate(2L, 2, GateType.EXIT, op2);

        ParkingLot parkingLot = ParkingLot.getBuilder()
                .setId(1L)
                .setName("Airport Parking")
                .setAddress("Rajiv Gandhi International Airport, Hyd")
                .setParkingFloorList(List.of(floor1, floor2))
                .setGates(List.of(entryGate, exitGate))
                .setAllowedVehicleType(List.of(VehicleType.TWO_WHEELER, VehicleType.FOUR_WHEELER, VehicleType.LARGE))
                .setSpotAllotmentStrategy(new NearestFirstSpotAllotmentStrategy())
                .setFeeCalculationStrategy(new HourlyFeeCalculationStrategy())
                .build();

        //create a Controller object
        TicketController controller = new TicketController(new TicketService());

        System.out.println("======================================");
        System.out.println("  Welcome to " + parkingLot.getName());
        System.out.println("======================================");
        System.out.println();

        //scenario 1: Car enters and parks
        System.out.println("-- Scenario 1: Car enters --");
        Vehicle car1 = new Vehicle(1l, "TS-02-AB-1234", "Vinod", VehicleType.FOUR_WHEELER);
        Ticket ticket1 = controller.generateTicket(parkingLot, car1, entryGate);

        // Scenario 2: Bike enters and parks
        System.out.println("-- Scenario 2: Bike enters --");
        Vehicle bike1 = new Vehicle(2L, "DL-01-CD-1234", "Haswin", VehicleType.TWO_WHEELER);
        Ticket ticket2 = controller.generateTicket(parkingLot, bike1, entryGate);

        // Scenario 3: Another car enters
        System.out.println("-- Scenario 3: Another car enters --");
        Vehicle car2 = new Vehicle(3L, "DL-01-CD-5678", "Harsh", VehicleType.FOUR_WHEELER);
        Ticket ticket3 = controller.generateTicket(parkingLot, car2, entryGate);

        // Scenario 4: Car 1 exits - full payment in cash
        System.out.println("- Scenario 4: Car 1 exits (full cash payment) --");
        Bill bill1 = controller.generateBill(parkingLot, ticket1, exitGate);
//        controller.processPayment();


    }
}
