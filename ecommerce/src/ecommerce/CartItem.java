package ecommerce;

import java.util.UUID;

public class CartItem {
    public int itemQuantity;
    public Product product;
    public String id;

    public CartItem(Product product){
        this.product = product;
        this.itemQuantity = 1;
        this.id = UUID.randomUUID().toString();
    }

    public int getItemQuantity(){
        return this.itemQuantity;
    }

    public Product getProduct(){
        return this.product;
    }

    //get cart item id
    public String getItemID(){
        return this.id;
    }

}
