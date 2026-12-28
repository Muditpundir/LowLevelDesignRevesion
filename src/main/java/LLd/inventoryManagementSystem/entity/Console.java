package LLd.inventoryManagementSystem.entity;

public class Console {

    public void addedToCartMessage() {
        System.out.println("Added to cart succesfull ");
    }

    public void outOfStockMessage() {
        System.out.println("Out of stock");
    }

    public void proccessPaymentStatus(User user, int total,boolean done) {
        if(done==false){
            System.out.println("Payment fail returning money....... sorry ");
            return;
        }
        System.out.println();
        System.out.println("Payment processed for user " + user.getName());
        System.out.println("Total: " + total);
        System.out.println();
    }

    public  void addingItemToInventory(){
        System.out.println("Adding itesm to inventory");
    }
}
