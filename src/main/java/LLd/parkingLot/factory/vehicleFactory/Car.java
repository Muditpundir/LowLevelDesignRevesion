package LLd.parkingLot.factory.vehicleFactory;

import LLd.parkingLot.entities.ParkingType;

public class Car extends   vehicle{
    @Override
    public ParkingType getParkingType() {
        return  this.parkingType;
    }
}
