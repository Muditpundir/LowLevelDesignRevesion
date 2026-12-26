package LLd.parkingLot.service;

import LLd.parkingLot.model.ParkingBuilding;
import LLd.parkingLot.model.ParkingSlot;
import LLd.parkingLot.model.Ticket;
import LLd.parkingLot.vehicleFactory.vehicle;
import LLd.parkingLot.paymentStrategy.PaymentStrategy;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class ParkingManageMenSystem {

    private ParkingBuilding building;


    public  ParkingManageMenSystem(ParkingBuilding building){
        this.building=building;

    }


    public synchronized Ticket getParkingSlot(vehicle vehicle){
        ParkingSlot slot=building.getNearestSlotFreeForParking(vehicle);
        Ticket ticket=null;
        if(slot!=null){
            
             ticket=parkInSlot(vehicle,slot);
            printTicket(ticket);
            
        }
        else {
            System.out.println("Parking not available sorry");
        }
        return  ticket;
    }
    private   Ticket parkInSlot(vehicle vehicle,ParkingSlot slot){
        slot.setOccupied(true);
        slot.setVehicletype(vehicle);
        Ticket ticket=new Ticket(slot);
        return ticket;
    }
    private void printTicket(Ticket ticket){
        System.out.println("Here is ur genrated ticket");
        System.out.println("----- Info -------- ");
        System.out.println("Parking type " +ticket.slot.getParkingType());
        System.out.println("Entry time: "+ ticket.entryTime.toString());
        System.out.println("Ticket id "+ticket.ticketId);
        System.out.println();

    }
    
    public  synchronized void checkOut(Ticket ticket,PaymentStrategy paymentStrategy){
        if(ticket==null||ticket.closed){
            System.out.println("invalid ticket");
            return;
        }

        LocalDateTime entryTime=ticket.entryTime;
        LocalDateTime exitTime=LocalDateTime.now();
        long hours = ChronoUnit.HOURS.between(
                entryTime,
                exitTime
        );
        paymentStrategy.processPayment(hours*ticket.slot.getParkingType().price);
        ticket.slot.setOccupied(false);
        ticket.closed=true;
        ticket.slot.setVehicletype(null);
        //Logic for
    }
}
