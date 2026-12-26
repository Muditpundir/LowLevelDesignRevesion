package LLd.parkingLot.paymentStrategy;

public class Cash implements PaymentStrategy{
    @Override
    public boolean processPayment(long totalAmount) {
        System.out.println("Processing payment through cash");
        return  true;
    }
}
