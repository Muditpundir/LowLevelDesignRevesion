package LLd.parkingLot.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;


public class Ticket {

    public LocalDateTime entryTime;
    public ParkingSlot slot;
    public BigDecimal ticketId;
    public  boolean closed;

    public Ticket(ParkingSlot slot){
        this.slot=slot;
        this.entryTime=LocalDateTime.now();
        ticketId= BigDecimal.valueOf(ThreadLocalRandom.current().nextInt(0,100));
    }
}
