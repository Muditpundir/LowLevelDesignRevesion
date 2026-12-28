package LLd.inventoryManagementSystem.state;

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

    private  MachineState state;

    public  InventoryMachine(){
        items=new ArrayList<>();
        console=new Console();
        state=new AvailableState();
    }
    public  void startSelectingProducts(){state=new AvailableState();}
    public void addItemsToMyCart(Products item, User user){
        state.addItemToCart(this,item,user);
    }
    public  void moveToCheckOut(){state=new ProcessingState();}
    public  void processPayment(User user,PaymentStrategy strategy){state.proccessPayment(this,user,strategy);
    state=new AvailableState();
    }


    public  void addItems(InventoryItems item){
        items.add(item);
    }

     synchronized  void addItemToCart(Products item, User user) {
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

       synchronized  void proccessPayment(User user, PaymentStrategy strategy){
        int total=getCartTotal(user);
       boolean done= strategy.processPayment(total);
       console.proccessPaymentStatus(user,total);

    }
     int getCartTotal(User user){
        int total=0;
        for(InventoryItems inventoryItems:user.getCart()){
            total+=inventoryItems.getPrice();
        }
        return total;
    }


}
