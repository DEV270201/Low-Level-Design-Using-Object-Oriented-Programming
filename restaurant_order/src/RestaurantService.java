import java.util.HashMap;

public class RestaurantService {
    public HashMap<String, Restaurant> restaurants;

    RestaurantService(){
        this.restaurants = new HashMap<>();
    }

    public Restaurant getRestaurant(String restID){
        return restaurants.get(restID);
    }

    public Restaurant addRestaurant(String name, String address){
        Restaurant rest = new Restaurant(name,address);
        restaurants.put(rest.getRestaurantID(),rest);
        return rest;
    }

    //remove restaurant
}
