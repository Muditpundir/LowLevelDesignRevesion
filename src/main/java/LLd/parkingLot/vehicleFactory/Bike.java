package LLd.parkingLot.vehicleFactory;

import LLd.parkingLot.model.ParkingType;

public class Bike extends vehicle {

    @Override
    public ParkingType getParkingType() {
        return  this.parkingType;
    }
}
