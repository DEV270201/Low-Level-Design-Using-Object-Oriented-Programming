package ecommerce;

import java.util.UUID;

public class User {
    public String name;
    public String email;
    public String id;
    public Cart cart;

    public User(String name, String email){
        this.name = name;
        this.email = email;
        this.id = UUID.randomUUID().toString();
        this.cart = null;
    }

    //add cart
   public Cart addCart(){
        this.cart = new Cart();
        return cart;
   }

}
