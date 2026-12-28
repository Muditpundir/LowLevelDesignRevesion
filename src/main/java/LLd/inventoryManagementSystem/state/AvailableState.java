package LLd.inventoryManagementSystem.state;

import LLd.inventoryManagementSystem.entity.Products;
import LLd.inventoryManagementSystem.entity.User;
import LLd.inventoryManagementSystem.service.InventoryMachine;

public class AvailableState extends  MachineState{

    public synchronized  void addItemToCart(InventoryMachine machine, Products item, User user){
        machine.addItemToCart(item,user);
    }
}
