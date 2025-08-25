import java.util.HashMap;

public class OrderService {
    public HashMap<String,Order> orders;

    OrderService(){
        this.orders = new HashMap<>();
    }

    public Order createOrder(User user, Restaurant restaurant){

        Order order =  new Order(user,restaurant);
        orders.put(order.getOrderID(),order);
        return order;
    }

    public void addItemOrder(String orderId, OrderItem item){
        if(!orders.containsKey(orderId)){
            System.out.println("No such order");
            return;
        }

        Order order = orders.get(orderId);
        order.addOrderItem(item);
        return;
    }

    public void deleteOrder(String orderId){
        if(!orders.containsKey(orderId)){
            System.out.println("No such order!!");
            return;
        }

        orders.remove(orderId);
    }

    public void placeOrder(String orderId){
        if(!orders.containsKey(orderId)){
            System.out.println("No such order!!");
            return;
        }

        //create checkout service for final caculation
        double total = CheckoutService.calculateCharges(orders.get(orderId));
        System.out.println("Price: " + total);
    }
}
