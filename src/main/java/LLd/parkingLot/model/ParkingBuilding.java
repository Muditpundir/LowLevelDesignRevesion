package LLd.parkingLot.model;

import LLd.parkingLot.vehicleFactory.vehicle;

import java.util.ArrayList;
import java.util.List;

public class ParkingBuilding {
    public List<Floor> parkingFloors;


    public ParkingBuilding(){
        parkingFloors=new ArrayList<>();
    }

    public ParkingSlot getNearestSlotFreeForParking(vehicle parkingType){
        for(Floor floor:parkingFloors){
            for(ParkingSlot slot: floor.getParkingSlotList(parkingType.getParkingType())){
                if(slot.isOccupied()==false) {
                    return slot;
                }
            }
        }
        return  null;
    }
    public void addParkingFloor(Floor floor){
        parkingFloors.add(floor);
    }


}
