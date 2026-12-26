package org.example;

import LLd.TicTacToe.Console.TicTacToeConsole;
import LLd.TicTacToe.Entity.User;
import LLd.TicTacToe.gameRules.GameRule;
import LLd.TicTacToe.gameRules.TicTacToeGameRules;
import LLd.TicTacToeV2.console.TicTacToeGameConsole;
import LLd.TicTacToeV2.context.Game;
import LLd.TicTacToeV2.entities.Board;
import LLd.TicTacToeV2.entities.Player;
import LLd.TicTacToeV2.strategy.DiagonalWinning;
import LLd.parkingLot.ParkingManageMenSystem;
import LLd.parkingLot.entities.*;
import LLd.parkingLot.factory.vehicleFactory.VehicleFactory;
import LLd.parkingLot.factory.vehicleFactory.vehicle;
import LLd.parkingLot.paymentStrategy.UPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        VehicleFactory factory=new VehicleFactory();

        Floor floor1=new Floor(1);
        List<ParkingSlot>parkingSlots=new ArrayList<>(Arrays.asList(new ParkingSlot(ParkingType.BIKE),
                new ParkingSlot(ParkingType.CAR),new ParkingSlot(ParkingType.TRUCK)));
        floor1.addParkingSlot(parkingSlots);


        Floor floor2=new Floor(1);
       parkingSlots=new ArrayList<>(Arrays.asList(new ParkingSlot(ParkingType.BIKE),
                new ParkingSlot(ParkingType.CAR),new ParkingSlot(ParkingType.TRUCK)));
        floor2.addParkingSlot(parkingSlots);


        ParkingBuilding parkingBuilding=new ParkingBuilding();
        parkingBuilding.addParkingFloor(floor1);
        parkingBuilding.addParkingFloor(floor2);

        ParkingManageMenSystem parkingManageMenSystem=new ParkingManageMenSystem(parkingBuilding);

        parkingManageMenSystem.getParkingSlot(factory.createBike("nbm"));
        parkingManageMenSystem.getParkingSlot(factory.createCar("nbma"));
        parkingManageMenSystem.getParkingSlot(factory.createCar("nbmf"));
       Ticket ticket= parkingManageMenSystem.getParkingSlot(factory.createBike("nbmaa"));
        parkingManageMenSystem.checkOut(ticket,new UPI());
        parkingManageMenSystem.getParkingSlot(factory.createBike("nbmad"));










    }
}