import java.util.ArrayList;

public class CheckoutService {
    public static double calculateCharges(Order order){
        //order would have list of order items
        double totalPrice = 0.0;
        ArrayList<OrderItem> items = order.getOrderItems();
        for(OrderItem item: items){
             totalPrice += item.getOrderItemPrice();
        }

        return totalPrice;
    }
}
