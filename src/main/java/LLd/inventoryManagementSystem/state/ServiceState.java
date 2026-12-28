package LLd.inventoryManagementSystem.state;

import LLd.inventoryManagementSystem.factoryItem.InventoryItems;
import LLd.inventoryManagementSystem.service.InventoryMachine;

public class ServiceState extends  MachineState{

    public  void addItems(InventoryMachine machine, InventoryItems item){
        machine.getConsole().addingItemToInventory();
        machine.addItems(item);
    }
}
