package LLd.inventoryManagementSystem.state;

import LLd.inventoryManagementSystem.entity.User;
import LLd.inventoryManagementSystem.paymentStrategy.PaymentStrategy;

public class ProcessingState extends  MachineState{

    public  synchronized  void proccessPayment(InventoryMachine machine, User user, PaymentStrategy strategy){
        machine.proccessPayment(user,strategy);
    }
}
