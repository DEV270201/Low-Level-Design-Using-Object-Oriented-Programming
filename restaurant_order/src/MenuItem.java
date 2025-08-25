public class MenuItem {
    public String id;
    public String name;
    public double price;
    public boolean isAvailable;

    MenuItem(String id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
        this.isAvailable = true;
    }

    public String getItemID(){
        return this.id;
    }

    public double getPrice(){
        return this.price;
    }
}
