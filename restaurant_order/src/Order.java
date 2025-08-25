import javax.xml.crypto.Data;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.UUID;

public class Order {
    public String id;
    public User user;
    public Restaurant restaurant;
    public HashMap<String,OrderItem> items;
    public Date time;

    Order(User user, Restaurant restaurant){
        this.user = user;
        this.restaurant = restaurant;
        this.id = UUID.randomUUID().toString();
        this.items = new HashMap<String,OrderItem>();
        this.time = new Date();
    }

    public void addOrderItem(OrderItem item){
        if(!restaurant.hasMenuItem(item.getMenuItem().getItemID())){
            System.out.println("Sorry cannot add this item since it is not of this restaurant");
            return;
        }

        items.put(item.getOrderItemID(),item);
        System.out.println("Item added into the menu");
    }

    public void removeOrderItem(String itemID){
        if(!items.containsKey(itemID)){
            System.out.println("Sorry this item is not there");
            return;
        }

        items.remove(itemID);
        System.out.println("Item removed!");
    }

    public String getOrderID(){
        return this.getOrderID();
    }

    public ArrayList<OrderItem> getOrderItems(){
        return new ArrayList<>(this.items.values());
    }

}
