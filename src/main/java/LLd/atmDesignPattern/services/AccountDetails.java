package LLd.atmDesignPattern.services;

import LLd.atmDesignPattern.Entity.Card;
import lombok.Getter;
@Getter
public class AccountDetails {

    private  final Card cardDetails;
    private  long bankBalance;

    public  AccountDetails(Card cardDetails,long bankBalance){
        this.cardDetails=cardDetails;
        this.bankBalance=bankBalance;
    }
     void reduceAmount(long am){
        this.bankBalance-=am;
    }

}
