package LLd.parkingLot.entities;

import java.time.LocalDateTime;
import LLd.parkingLot.factory.vehicleFactory.vehicle;


public class Ticket {

    public LocalDateTime entryTime;
    public ParkingSlot slot;

    public Ticket(ParkingSlot slot){
        this.slot=slot;
        this.entryTime=LocalDateTime.now();
    }
}
