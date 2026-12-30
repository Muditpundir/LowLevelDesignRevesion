package org.example;

import LLd.atmDesignPattern.Entity.Card;
import LLd.atmDesignPattern.services.AccountDetails;
import LLd.atmDesignPattern.services.AtmController;

public class Main {
    public static void main(String[] args) {


          Card card=new Card(750065,"Mudit pundir",3006);
          AccountDetails accountDetails=new AccountDetails(card,5000);
          AtmController atmController=new AtmController();
          atmController.addCash(14000);
          atmController.addAccount(accountDetails);
          atmController.moveToAvailabeState();
          atmController.withDrawMoney(card,31006,4500);
          atmController.withDrawMoney(card,3006,-100);
//          atmController.withDrawMoney(card,3006,300);
//          atmController.withDrawMoney(card,3006,200);







    }
}