package LLd.parkingLot.factory.vehicleFactory;

import LLd.parkingLot.entities.ParkingType;

public class Truck extends   vehicle{
    @Override
    public ParkingType getParkingType() {
        return  this.parkingType;
    }
}
