//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
           User user = new User("Devly", "hehehe");
           RestaurantService rservice = new RestaurantService();
           OrderService oservice = new OrderService();
           Restaurant rest = new Restaurant("Veg Treat", "hehehe");
           rest.addMenuItem(new MenuItem("I01", "Pav Bhaji", 100.0));
           rest.addMenuItem(new MenuItem("I02", "Sev Puri", 100.0));
           MenuItem m1 = rest.getMenuItem("I01");
           OrderItem item1 = new OrderItem(m1,2);
           Order order = oservice.createOrder(user,rest);
           oservice.addItemOrder(order.getOrderID(),item1);
           oservice.placeOrder(order.getOrderID());
           return;
        }
}