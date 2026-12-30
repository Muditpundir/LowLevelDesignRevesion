package LLd.atmDesignPattern.services;

public class AtmServiceState extends AtmState {

    public   void addAccount(AtmController controller, AccountDetails accountDetails){
        controller.addAccountToAtm(accountDetails);
    }

    public boolean addCash(AtmController controller, long amount){
        controller.addCashToAtm(amount);
         return  true;
    }

}
