package LLD3.ParkingLot.strategies.feeCalculationStrategy;

import LLD3.ParkingLot.models.EnumTypes.VehicleType;
import LLD3.ParkingLot.models.Ticket;

import java.util.Date;
import java.util.Map;
import java.util.Vector;

public class HourlyFeeCalculationStrategy implements FeeCalculationStrategy{
    private final Map<VehicleType, Double> hourlyRates = Map.of(
                VehicleType.TWO_WHEELER , 20.0,
                VehicleType.FOUR_WHEELER, 40.0,
                VehicleType.LARGE, 100.0
            );
    @Override
    public double calculateFee(Ticket ticket) {
        Date entryTime = ticket.getEntryTime();
        Date exitTime = new Date() ; //current time

        //calculate duration
        long durationMillis = exitTime.getTime() - entryTime.getTime();
        long durationHours = (long) Math.ceil(durationMillis/(1000*60*60)+1);

        //floor --> 3.5 --> 3
        //ceil --> 3.25 --> 4

        VehicleType vehicleType = ticket.getVehicle().getVehicleType();
        Double rate = hourlyRates.getOrDefault(vehicleType, 40.0);
        return rate * durationHours;

    }
}
