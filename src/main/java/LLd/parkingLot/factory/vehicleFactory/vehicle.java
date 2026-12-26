package LLd.parkingLot.factory.vehicleFactory;

import LLd.parkingLot.entities.ParkingType;

public abstract class vehicle {
    public String licenseNumber;
    public ParkingType parkingType;
    public abstract ParkingType getParkingType();
}
