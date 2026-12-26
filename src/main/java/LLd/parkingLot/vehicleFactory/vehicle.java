package LLd.parkingLot.vehicleFactory;

import LLd.parkingLot.model.ParkingType;

public abstract class vehicle {
    public String licenseNumber;
    public ParkingType parkingType;
    public abstract ParkingType getParkingType();
}
