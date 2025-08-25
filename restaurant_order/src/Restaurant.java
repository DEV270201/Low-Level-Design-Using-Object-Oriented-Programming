import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Restaurant {
    public String id;
    public String name;
    public String address;
    public Map<String,MenuItem> menu;

    Restaurant(String name, String address){
        this.id = UUID.randomUUID().toString();
        this.address = address;
        this.name = name;
        this.menu = new HashMap<String, MenuItem>();
    }

    public void addMenuItem(MenuItem item){
         menu.put(item.getItemID(),item);
    }

    public void removeMenuItem(String itemID){
        if(!menu.containsKey(itemID)){
            System.out.println("No such item exists....");
            return;
        }

        menu.remove(itemID);
        System.out.println("Item removed successfully!");
    }

    public MenuItem getMenuItem(String menuID){
        return this.menu.get(menuID);
    }

    public boolean hasMenuItem(String itemID){
        return menu.containsKey(itemID);
    }

    public String getRestaurantID(){
        return this.id;
    }


}
