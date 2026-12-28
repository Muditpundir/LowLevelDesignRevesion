package LLd.inventoryManagementSystem.paymentStrategy;

public class CoinStrategy implements  PaymentStrategy {

    @Override
    public boolean processPayment(int total) {
        System.out.println("Processing payment request for coins transaction for total: " + total);
        return false;
    }
}
