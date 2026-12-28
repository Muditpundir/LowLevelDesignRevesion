package org.example;

import LLd.inventoryManagementSystem.entity.Products;
import LLd.inventoryManagementSystem.entity.User;
import LLd.inventoryManagementSystem.factoryItem.ItemFactory;
import LLd.inventoryManagementSystem.paymentStrategy.CoinStrategy;
import LLd.inventoryManagementSystem.state.InventoryMachine;
import LLd.inventoryManagementSystem.state.AvailableState;
import LLd.inventoryManagementSystem.state.MachineState;
import LLd.inventoryManagementSystem.state.ProcessingState;
import LLd.inventoryManagementSystem.state.ServiceState;

public class Main {
    public static void main(String[] args) {



        ItemFactory factory=new ItemFactory();
        InventoryMachine inventoryMachine =new InventoryMachine();



        inventoryMachine.addItems(factory.createBiscuit(10));
        inventoryMachine.addItems(factory.createBread(60));
        inventoryMachine.addItems(factory.createMilk(35));

        User user=new User("Mudit","7500");
       inventoryMachine.startSelectingProducts();
       inventoryMachine.addItemsToMyCart(Products.BISCUT,user);
        inventoryMachine.addItemsToMyCart(Products.MILK,user);
        inventoryMachine.addItemsToMyCart(Products.BISCUT,user);
        inventoryMachine.addItemsToMyCart(Products.BREAD,user);
       inventoryMachine.moveToCheckOut();
       inventoryMachine.processPayment(user,new CoinStrategy());








    }
}