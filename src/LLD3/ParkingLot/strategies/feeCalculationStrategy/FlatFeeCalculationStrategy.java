package LLD3.ParkingLot.strategies.feeCalculationStrategy;

import LLD3.ParkingLot.models.Ticket;

public class FlatFeeCalculationStrategy implements FeeCalculationStrategy{


    @Override
    public double calculateFee(Ticket ticket) {
        return 100.0;
    }
}
