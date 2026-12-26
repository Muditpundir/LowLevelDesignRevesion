package LLd.parkingLot.entities;

import LLd.parkingLot.factory.vehicleFactory.vehicle;
import lombok.Data;
import lombok.Getter;

@Data
public class ParkingSlot {

    private vehicle vehicletype;
    private boolean occupied;
    private  ParkingType parkingType;

    public  ParkingSlot(ParkingType parkingType){
        this.parkingType=parkingType;
    }
}
