package org.example;

import LLd.inventoryManagementSystem.entity.Products;
import LLd.inventoryManagementSystem.entity.User;
import LLd.inventoryManagementSystem.factoryItem.ItemFactory;
import LLd.inventoryManagementSystem.paymentStrategy.CoinStrategy;
import LLd.inventoryManagementSystem.service.InventoryMachine;
import LLd.inventoryManagementSystem.state.AvailableState;
import LLd.inventoryManagementSystem.state.MachineState;
import LLd.inventoryManagementSystem.state.ProcessingState;
import LLd.inventoryManagementSystem.state.ServiceState;
import LLd.parkingLot.service.ParkingManageMenSystem;
import LLd.parkingLot.model.*;
import LLd.parkingLot.vehicleFactory.VehicleFactory;
import LLd.parkingLot.paymentStrategy.UPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {



        ItemFactory factory=new ItemFactory();
        InventoryMachine inventoryMachine =new InventoryMachine();
        MachineState serviceState=new ServiceState();
        MachineState availableState=new AvailableState();
        MachineState processingState=new ProcessingState();


        serviceState.addItems(inventoryMachine,factory.createBiscuit(10));
        serviceState.addItems(inventoryMachine,factory.createBread(60));
        serviceState.addItems(inventoryMachine,factory.createMilk(35));

        User user=new User("Mudit","7500");
        availableState.addItemToCart(inventoryMachine,Products.MILK,user);
        processingState.proccessPayment(inventoryMachine,user,new CoinStrategy());
;







    }
}