package LLd.parkingLot.paymentStrategy;

public class Card implements  PaymentStrategy{

    @Override
    public boolean processPayment(long totalAmount) {
        System.out.println("Payment through card");
        return  true;
    }
}
