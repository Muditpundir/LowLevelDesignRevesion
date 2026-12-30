package LLd.atmDesignPattern.services;

public class AtmServices {

    long totalCash;

     boolean addCashToAtm(long totalCash){
      this.totalCash+=totalCash;
      return  true;
    }
    boolean reduceCashAmount(long reduce){
       this.totalCash-=reduce;
       return  true;
    }

     long getAtmCash(){
     return  this.totalCash;
    }
    boolean transactionPossible(long amount){
        return  this.totalCash>=amount;
    }
}
