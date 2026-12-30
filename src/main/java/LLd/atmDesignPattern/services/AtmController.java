package LLd.atmDesignPattern.services;

import LLd.atmDesignPattern.Entity.AtmOperation;
import LLd.atmDesignPattern.Entity.Card;
import LLd.atmDesignPattern.console.AtmConsole;

import java.util.ArrayList;
import java.util.List;

public class AtmController {
    private AtmServices atmServices;
   private AtmConsole console;
    private  final List<AccountDetails>accountDetails;

    private AtmState state;
    public  AtmController(){
        this.atmServices=new AtmServices();
        console=new AtmConsole();
        accountDetails=new ArrayList<>();
        state=new AtmServiceState();
    }

    public  void moveToServiceState(){
        this.state=new AtmServiceState();
        console.show("Currently in service mode");
    }
    public  void moveToAvailabeState(){
        state=new OperatingStateAtm();
    }
    public void addAccount(AccountDetails details){
        state.addAccount(this,details);
    }
    public void addCash(long amount){
        state.addCash(this,amount);
    }
    public  boolean checkBankBalance(Card card, long pin, AtmOperation operation){
        return  state.checkBankBalance(this,card,pin,operation);
    }
    public  boolean withDrawMoney(Card card,long pin,long amount){
        return state.withDraw(this,card,pin,AtmOperation.WITHDRAW,amount);
    }
    public boolean insertCard(Card card,long pin){
        return state.validateCard(this,card,pin);
    }




       void addAccountToAtm(AccountDetails accountDetails){this.accountDetails.add(accountDetails);}

     boolean addCashToAtm(long amount){
        if(amount<=0){
            console.show("Negative not accepted");;
            return false;
        }
        atmServices.addCashToAtm(amount);
        return  true;
    }
     boolean performActionOnCard(Card card, long pin, AtmOperation operation){
        AccountDetails accountDetails1=fetchAccount(card);
        if(accountDetails1==null)return  false;
        console.show("bank balance"+accountDetails1.getBankBalance());
        return  true;
    }
       synchronized boolean performActionOnCard(Card card, long pin, AtmOperation operation, long amount){
        AccountDetails accountDetails1=fetchAccount(card);
        if(accountDetails1==null)return false;
       return processWithdraw(amount,accountDetails1);

    }

     boolean insertAtmAndEnterPin(Card card, long pin){
        if(card.getPin()==pin){
            console.show("Logged in");
            return  true;
        }
        else console.show("Invalid details");
        return  false;

    }
       AccountDetails fetchAccount(Card card){
        AccountDetails accountDetails1=accountDetails.stream().filter(i->i.getCardDetails().equals(card)).findAny().orElse(null);
        if(accountDetails==null) {
            console.show("No account associated");
            return null;
        }
        return  accountDetails1;
    }

      boolean enoughInAtm(long am){
         return atmServices.transactionPossible(am);
      }
       boolean processWithdraw(long amount,AccountDetails accountDetails1){
        boolean pos= atmServices.transactionPossible(amount);
        if(!pos) {
            console.show("Not enough in atm for withdrawl");
            return false;
        }
        if(accountDetails1.getBankBalance()<amount){
            console.show("Not enough in ur account");
            return  false;
        }
        if(amount<=0){
            console.show("Entered amount is less then 100");
            return  false;
        }
        accountDetails1.reduceAmount(amount);
        atmServices.reduceCashAmount(amount);
        console.show("bank balance"+accountDetails1.getBankBalance());
        return  true;
    }

}
