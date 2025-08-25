package ecommerce;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Cart {
    public Map<String,CartItem> cart_items;

    public Cart(){
        cart_items = new HashMap<String,CartItem>();
    }

    //add product
    public CartItem addProduct(Product product){
        if(product.quantity - 1 < 0)
            return null;
        CartItem cartitem = new CartItem(product);
        cart_items.put(cartitem.getItemID(), cartitem);
        return cartitem;
    }

    //remove product
    public boolean removeProduct(String cartItemID){
        if(!cart_items.containsKey(cartItemID)){
            return false;
        }

        CartItem cartitem = cart_items.remove(cartItemID);
        cartitem.product.quantity += cartitem.itemQuantity;
        return true;
    }

//    update Quantity
public boolean updateQuantity(String cartItemID, int quantity){
        CartItem cartItem = cart_items.get(cartItemID);
    if(cartItem.product.quantity - quantity >= 0){
        cartItem.itemQuantity += quantity;
        cartItem.product.quantity -= quantity;
        return true;
    }

    return false;
}

//checkout

    public double checkoutItems(Discount discountStrategy){
        return new CheckoutService().getCheckoutPrice(this, discountStrategy);
    }

}
