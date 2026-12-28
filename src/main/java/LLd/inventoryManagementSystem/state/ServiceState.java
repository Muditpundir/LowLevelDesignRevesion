package LLd.inventoryManagementSystem.state;

import LLd.inventoryManagementSystem.factoryItem.InventoryItems;

public class ServiceState extends  MachineState{

    public  void addItems(InventoryMachine machine, InventoryItems item){
        machine.getConsole().addingItemToInventory();
        machine.addItems(item);
    }

    @Override
    public MachineState next() {
        return new AvailableState();
    }
}
