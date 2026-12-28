package LLd.inventoryManagementSystem.state;

import LLd.inventoryManagementSystem.entity.User;
import LLd.inventoryManagementSystem.paymentStrategy.PaymentStrategy;

public class ProcessingState extends  MachineState{

    public  synchronized  boolean proccessPayment(InventoryMachine machine, User user, PaymentStrategy strategy){
        return machine.proccessPayment(user,strategy);
    }

    @Override
    public MachineState next() {
          return  new AvailableState();
    }
}
