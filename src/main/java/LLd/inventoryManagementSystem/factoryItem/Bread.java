package LLd.inventoryManagementSystem.factoryItem;

import LLd.inventoryManagementSystem.entity.Products;
import LLd.inventoryManagementSystem.factoryItem.InventoryItems;

public class Bread extends InventoryItems {
    public Bread(int price){
        super(price, Products.BREAD);
    }
}
