package LLd.parkingLot.vehicleFactory;

import LLd.parkingLot.model.ParkingType;

public class Car extends   vehicle{
    @Override
    public ParkingType getParkingType() {
        return  this.parkingType;
    }
}
