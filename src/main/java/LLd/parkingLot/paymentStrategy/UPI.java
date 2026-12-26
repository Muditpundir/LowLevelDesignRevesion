package LLd.parkingLot.paymentStrategy;

public class UPI implements PaymentStrategy{

    @Override
    public boolean processPayment(long totalAmount) {
        System.out.println("Payment has been processed");
        return  true;
    }
}
