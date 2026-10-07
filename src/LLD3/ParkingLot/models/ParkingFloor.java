package LLD3.ParkingLot.models;

import LLD3.ParkingLot.models.EnumTypes.ParkingFloorStatus;
import LLD3.ParkingLot.models.EnumTypes.ParkingSpotStatus;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private Long id;
    private int floorNumber;
    private int capacity;
    private List<ParkingSpot> parkingSpots;
    private ParkingFloorStatus parkingFloorStatus;

    public ParkingFloor(Long id, int floorNumber, int capacity) {
        this.id = id;
        this.floorNumber = floorNumber;
        this.capacity = capacity;
        this.parkingSpots = new ArrayList<>();
        this.parkingFloorStatus = ParkingFloorStatus.OPERATIONAL;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public void setParkingSpots(List<ParkingSpot> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }

    public ParkingFloorStatus getParkingFloorStatus() {
        return parkingFloorStatus;
    }

    public void setParkingFloorStatus(ParkingFloorStatus parkingFloorStatus) {
        this.parkingFloorStatus = parkingFloorStatus;
    }

    public void addParkingSpot(ParkingSpot spot){
        parkingSpots.add(spot);
        spot.setParkingFloor(this);
    }

    public boolean isFullCapacity(){
        return parkingSpots.stream().allMatch(x -> x.getParkingSpotStatus() != ParkingSpotStatus.AVAILABLE);
    }
}
