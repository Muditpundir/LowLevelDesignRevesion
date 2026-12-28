package LLd.inventoryManagementSystem.service;

import LLd.inventoryManagementSystem.entity.Console;
import LLd.inventoryManagementSystem.entity.Products;
import LLd.inventoryManagementSystem.entity.User;
import LLd.inventoryManagementSystem.factoryItem.InventoryItems;
import LLd.inventoryManagementSystem.paymentStrategy.PaymentStrategy;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class InventoryMachine {

    private List<InventoryItems> items;
    @Getter
    private Console console;

    public  InventoryMachine(){
        items=new ArrayList<>();
        console=new Console();
    }

    public  void addItems(InventoryItems item){
        items.add(item);
    }

    public synchronized  void addItemToCart(Products item, User user) {
        boolean pos = false;
        for (InventoryItems inventoryItem : items) {
            if (inventoryItem.getProductName().equals(item) && inventoryItem.isInCart() == false) {
                console.addedToCartMessage();
                inventoryItem.setInCart(true);
                user.addToCart(inventoryItem);
                return;
            }
        }
        console.outOfStockMessage();
    }

    public  synchronized  void proccessPayment(User user, PaymentStrategy strategy){
        int total=getCartTotal(user);
       boolean done= strategy.processPayment(total);
       console.proccessPaymentStatus(user,total);

    }
    public int getCartTotal(User user){
        int total=0;
        for(InventoryItems inventoryItems:user.getCart()){
            total+=inventoryItems.getPrice();
        }
        return total;
    }


}
