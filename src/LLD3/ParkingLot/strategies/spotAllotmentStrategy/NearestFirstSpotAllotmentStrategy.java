package LLD3.ParkingLot.strategies.spotAllotmentStrategy;

import LLD3.ParkingLot.models.EnumTypes.ParkingFloorStatus;
import LLD3.ParkingLot.models.EnumTypes.ParkingSpotStatus;
import LLD3.ParkingLot.models.EnumTypes.VehicleType;
import LLD3.ParkingLot.models.ParkingFloor;
import LLD3.ParkingLot.models.ParkingSpot;

import java.util.List;

public class NearestFirstSpotAllotmentStrategy implements SpotAllotmentStrategy {

    @Override
    public ParkingSpot findSpot(VehicleType vehicleType, List<ParkingFloor> floors) {
        //Iterate floors from lowest to highest
        for (ParkingFloor floor : floors) {
            if (floor.getParkingFloorStatus() != ParkingFloorStatus.OPERATIONAL) {
                continue;
            }

            //Find the first available spot matching the vehicle type
            for (ParkingSpot spot : floor.getParkingSpots()) {
                if (spot.getParkingSpotStatus() == ParkingSpotStatus.AVAILABLE
                        && spot.getVehicleType() == vehicleType) {
                    return spot;
                }
            }
        }
        //No spot available
        return null;
    }
}