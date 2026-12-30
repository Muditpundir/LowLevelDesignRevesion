package LLd.atmDesignPattern.services;

import LLd.atmDesignPattern.Entity.AtmOperation;
import LLd.atmDesignPattern.Entity.Card;

public abstract class AtmState {

    public    void addAccount(AtmController controller, AccountDetails accountDetails){
        throw new RuntimeException("Can't add account in current state");
    }

    public boolean addCash(AtmController controller, long amount){
        throw new RuntimeException("Can't add cash in current state");

    }
    public boolean checkBankBalance(AtmController controller, Card card, long pin, AtmOperation operation){

        throw new RuntimeException("Can't fetch account balance in current state");
    }
    public   synchronized boolean withDraw(AtmController controller, Card card, long pin, AtmOperation operation, long amount){
        throw new RuntimeException("Can't Withdraw amount in current state");

    }
    public synchronized boolean validateCard(AtmController controller,Card card,long pin){
        throw  new RuntimeException("Can't validate card in service mode");
    }

}
