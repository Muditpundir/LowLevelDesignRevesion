package LLd.atmDesignPattern.services;

import LLd.atmDesignPattern.Entity.AtmOperation;
import LLd.atmDesignPattern.Entity.Card;

public class OperatingStateAtm extends AtmState {

    public boolean checkBankBalance(AtmController controller, Card card, long pin, AtmOperation operation){
       return controller.performActionOnCard(card, pin, operation);
    }
    public   synchronized boolean withDraw(AtmController controller, Card card, long pin, AtmOperation operation, long amount){
      boolean pos=controller.performActionOnCard(card,pin,operation,amount);
       boolean suff=controller.enoughInAtm(amount);
       if(suff==false)controller.moveToServiceState();
       return pos;
    }
}
