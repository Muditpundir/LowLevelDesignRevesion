package LLd.parkingLot.entities;

import lombok.Getter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Floor {

    @Getter
    private final int floorNum;
    private final Map<ParkingType, List<ParkingSlot>> parkingSlotsMap;

    public Floor(int floorNum){
       this.floorNum=floorNum;
       parkingSlotsMap=new HashMap<>();
    }
    public void addParkingSlot(List<ParkingSlot> parkingSlots){
       for(ParkingSlot parkingSlot:parkingSlots){
                  List<ParkingSlot>parkingSlots1  =parkingSlotsMap.getOrDefault(parkingSlot.getParkingType(),new ArrayList<>());
           parkingSlots1.add(parkingSlot);
           parkingSlotsMap.put(parkingSlot.getParkingType(),parkingSlots1);

       }


    }
    public  List<ParkingSlot> getParkingSlotList(ParkingType parkingType){
        return  parkingSlotsMap.getOrDefault(parkingType,List.of());
    }
}
