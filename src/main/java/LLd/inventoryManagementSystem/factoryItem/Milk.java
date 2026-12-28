package LLd.inventoryManagementSystem.factoryItem;

import LLd.inventoryManagementSystem.entity.Products;
import LLd.inventoryManagementSystem.factoryItem.InventoryItems;

public class Milk extends InventoryItems {
    public Milk(int price){
        super(price, Products.MILK);
    }
}
