package LLd.inventoryManagementSystem.state;

import LLd.inventoryManagementSystem.entity.Products;
import LLd.inventoryManagementSystem.entity.User;
import LLd.inventoryManagementSystem.factoryItem.InventoryItems;
import LLd.inventoryManagementSystem.paymentStrategy.PaymentStrategy;
import LLd.inventoryManagementSystem.service.InventoryMachine;
import lombok.Getter;

public abstract class MachineState {


    public synchronized  void addItemToCart(InventoryMachine machine,Products item, User user){
        throw new RuntimeException("Not available to add item to cart");
    }

    public  void addItems(InventoryMachine machine,InventoryItems item){
        throw new RuntimeException("Not available to add item to Inventory");
    }

    public  synchronized  void proccessPayment(InventoryMachine machine,User user, PaymentStrategy strategy){
        throw new RuntimeException("Not available For payment");
    }
    }
