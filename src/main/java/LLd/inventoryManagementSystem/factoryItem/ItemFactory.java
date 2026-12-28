package LLd.inventoryManagementSystem.factoryItem;

public class ItemFactory {

    public InventoryItems createBiscuit(int price){

        return  new Biscut(price);
    }
    public InventoryItems createMilk(int price){

        return  new Milk(price);
    }
    public InventoryItems createBread(int price){

        return  new Bread(price);
    }

}
