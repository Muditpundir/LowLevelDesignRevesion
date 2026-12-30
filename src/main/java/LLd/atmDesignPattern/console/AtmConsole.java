package LLd.atmDesignPattern.console;

public class AtmConsole {

    public  void validCard(){
        System.out.println("---------------");
        System.out.println("Valid card details");
        System.out.println("---------------");

    }
    public  void invalidCard(){
        System.out.println("xxxxxxxxxxxxx");
        System.out.println("InValid card details");
        System.out.println("xxxxxxxxxxxxx");
    }
    public  void noAccountAssociatedWithCard(){
        System.out.println("xxxxxxxxxxxxx");
        System.out.println("Account not found");
        System.out.println("xxxxxxxxxxxxx");
    }
    public  void printBankBalance(long balance){
        System.out.println("xxxxxxxxxxxxx");
        System.out.println("Your bank balance is "+balance);
        System.out.println("xxxxxxxxxxxxx");
    }
    public  void notEnoughCashInAtm(){
        System.out.println("xxxxxxxxxxxxx");
        System.out.println("Sorry try again later not enough cash ");
        System.out.println("xxxxxxxxxxxxx");
    }
    public  void notEnoughInAccount(){
        System.out.println("xxxxxxxxxxxxx");
        System.out.println("Not enough in account");
        System.out.println("xxxxxxxxxxxxx");
    }
    public  void inServiceMode(){
        System.out.println("Currently in service mode");
    }

    public void wrongInput(){
        System.out.println("We gott you");
    }
}
