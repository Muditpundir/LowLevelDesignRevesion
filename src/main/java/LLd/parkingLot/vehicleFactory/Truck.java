package LLd.parkingLot.vehicleFactory;

import LLd.parkingLot.model.ParkingType;

public class Truck extends   vehicle{
    @Override
    public ParkingType getParkingType() {
        return  this.parkingType;
    }
}
