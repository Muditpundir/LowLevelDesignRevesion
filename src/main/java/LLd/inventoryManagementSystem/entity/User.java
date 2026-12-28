package LLd.inventoryManagementSystem.entity;

import LLd.inventoryManagementSystem.factoryItem.InventoryItems;
import lombok.Data;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;


public class User {
    @Getter
    private  String phoneNum;
    @Getter
    private  String name;
    @Getter
    private List<InventoryItems> cart;


    public User(String name,String phoneNum){
        this.name=name;
        this.phoneNum=phoneNum;
        cart=new ArrayList<>();
    }
    public  void addToCart(InventoryItems items){
        cart.add(items);
    }
    public  void emptyCart(){this.cart=new ArrayList<>();}
}
