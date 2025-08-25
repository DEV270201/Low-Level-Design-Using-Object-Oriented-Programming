package ecommerce;

import java.util.UUID;

public class Product {
    public String name;
    public String id;
    public double price;
    public int quantity;
    public boolean isEnabled;

    Product(String name, double price){
        this.name = name;
        this.id = UUID.randomUUID().toString();
        this.quantity = 10;
        this.price = price;
        this.isEnabled = true;
    }

    //update product stock
    public boolean updateStock(int stock){
        if(!this.isEnabled){
            return false;
        }
        this.quantity += stock;
//        System.out.println("Stock updated @ " + this.name);
        return true;
    }

    //update status of product
    public Product updateProductStatus(){
        if(this.isEnabled){
            this.isEnabled = false;
            return null;
        }
            this.isEnabled = true;
            this.quantity = 10;
            return this;
    }

    public double getProductPrice(){
        return this.price;
    }
}
