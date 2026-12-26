package LLd.parkingLot.entities;

public enum ParkingType {
    BIKE(10),CAR(20),TRUCK(40);
    public  int price;
    ParkingType(int price){
        this.price=price;
    }
    public  int getPrice(){return  this.price;}
}
