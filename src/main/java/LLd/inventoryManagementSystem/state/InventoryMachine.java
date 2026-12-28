package LLd.inventoryManagementSystem.state;

import LLd.inventoryManagementSystem.entity.Console;
import LLd.inventoryManagementSystem.entity.Products;
import LLd.inventoryManagementSystem.entity.User;
import LLd.inventoryManagementSystem.factoryItem.InventoryItems;
import LLd.inventoryManagementSystem.paymentStrategy.PaymentStrategy;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class InventoryMachine {

    private List<InventoryItems> items;
    @Getter
    private Console console;

    private  MachineState state;

    public  InventoryMachine(){
        items=new ArrayList<>();
        console=new Console();
        state=new ServiceState();
    }
    public  void addItemsToInventory(InventoryItems item){
        state.addItems(this,item);
    }
    public  void machineReady(){
       state= state.next();
    }
    public  void startSelectingProducts(){state=state.next();}
    public void addItemsToMyCart(Products item, User user){
        state.addItemToCart(this,item,user);
    }
    public  void moveToCheckOut(){state=state.next();}
    public  void processPayment(User user,PaymentStrategy strategy){
      boolean done= state.proccessPayment(this,user,strategy);
       if(done) state=state.next();
    }


      void addItems(InventoryItems item){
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

       synchronized  boolean proccessPayment(User user, PaymentStrategy strategy){
        int total=getCartTotal(user);
        boolean done= strategy.processPayment(total);
        console.proccessPaymentStatus(user,total,done);
        if(done)user.emptyCart();
        return  done;
    }
     int getCartTotal(User user){
        int total=0;
        for(InventoryItems inventoryItems:user.getCart()){
            total+=inventoryItems.getPrice();
        }
        return total;
    }


}
