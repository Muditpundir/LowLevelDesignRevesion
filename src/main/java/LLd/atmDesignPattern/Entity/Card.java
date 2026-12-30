package LLd.atmDesignPattern.Entity;

import lombok.Getter;

@Getter
public class Card {
    private final long cardNumber;
    private  final String cardHolderName;

    private final long pin;

    public  Card(long cardNumber,String cardHolderName,long pin){
        this.cardNumber=cardNumber;
        this.cardHolderName=cardHolderName;
        this.pin=pin;
    }

}
