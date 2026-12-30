package LLd.atmDesignPattern.services;

import LLd.atmDesignPattern.Entity.AtmOperation;
import LLd.atmDesignPattern.Entity.Card;

public class OperatingStateAtm extends AtmState {

    public boolean checkBankBalance(AtmController controller, Card card, long pin, AtmOperation operation){

        if(validateCard(controller,card,pin)==false)return  false;
        return controller.performActionOnCard(card, pin, operation);
    }
    public   synchronized boolean withDraw(AtmController controller, Card card, long pin, AtmOperation operation, long amount){

      if(validateCard(controller,card,pin)==false)return  false;
       boolean pos=controller.performActionOnCard(card,pin,operation,amount);
       boolean suff=controller.enoughInAtm(amount);
       if(pos==false&&suff==false)controller.moveToServiceState();
       return pos;
    }
    public synchronized boolean validateCard(AtmController controller,Card card,long pin) {
       return  controller.insertAtmAndEnterPin(card,pin);
    }
}
