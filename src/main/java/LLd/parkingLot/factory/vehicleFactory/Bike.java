package LLd.parkingLot.factory.vehicleFactory;

import LLd.parkingLot.entities.ParkingType;

public class Bike extends vehicle {

    @Override
    public ParkingType getParkingType() {
        return  this.parkingType;
    }
}
