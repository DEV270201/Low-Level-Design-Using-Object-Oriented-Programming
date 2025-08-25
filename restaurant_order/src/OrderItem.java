public class OrderItem {
    public String id;
    public int quantity;
    public MenuItem item;

    OrderItem(MenuItem item, int quantity){
        this.item = item;
        this.quantity = quantity;
    }

    public MenuItem getMenuItem(){
        return this.item;
    }

    public void updateQuantity(int quant){
        this.quantity += quant;
    }

    public String getOrderItemID(){
        return this.id;
    }

    public double getOrderItemPrice(){
        return quantity * item.getPrice();
    }


}
