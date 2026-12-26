package LLd.parkingLot.factory.vehicleFactory;

import LLd.parkingLot.entities.ParkingType;

public class VehicleFactory {

    public vehicle createCar(String licenseNumber){
        Car car=new Car();
        car.licenseNumber=licenseNumber;
        car.parkingType= ParkingType.CAR;
        return car;
    }
    public  vehicle createBike(String licenseNumber){
        Bike bike=new Bike();
        bike.licenseNumber=licenseNumber;
        bike.parkingType= ParkingType.BIKE;
        return bike;
    }

    public  vehicle createTruck(String licenseNumber){
        Truck truck=new Truck();
        truck.licenseNumber=licenseNumber;
        truck.parkingType= ParkingType.TRUCK;
        return truck;
    }

}
