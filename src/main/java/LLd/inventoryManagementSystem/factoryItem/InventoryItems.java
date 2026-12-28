package LLd.inventoryManagementSystem.factoryItem;

import LLd.inventoryManagementSystem.entity.Products;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Data
public abstract class InventoryItems {
    private Products productName;

    private int price;



    private boolean inCart;


    public InventoryItems( int price, Products products) {
        this.price=price;
        this.productName=products;
    }
}
