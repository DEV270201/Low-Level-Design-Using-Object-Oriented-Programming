import java.util.UUID;

public class Customer {
    public String id;
    public String name;

    Customer(String name){
        this.id = UUID.randomUUID().toString();
        this.name = name;
    }

    public String getCustomerID(){
        return this.id;
    }
}
