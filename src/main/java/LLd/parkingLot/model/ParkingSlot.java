package LLd.parkingLot.model;

import LLd.parkingLot.vehicleFactory.vehicle;
import lombok.Data;

@Data
public class ParkingSlot {

    private vehicle vehicletype;
    private boolean occupied;
    private  ParkingType parkingType;

    public  ParkingSlot(ParkingType parkingType){
        this.parkingType=parkingType;
    }
}
