import java.time.LocalDateTime;
import java.util.UUID;

public class Package {
    public String id;
    public String name;
    public LockerSize requiredSize;
    public DeliveryStatus status;
    public LocalDateTime deliveryTime;
    public Customer customer;

    Package(String name, LockerSize requiredSize, Customer customer){
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.requiredSize = requiredSize;
        this.deliveryTime = null;
        this.status = DeliveryStatus.SHIPPED;
        this.customer = customer;
    }

    public String getPackageID(){
        return this.id;
    }

    public LockerSize getRequiredSize(){
        return this.requiredSize;
    }

    public void updateStatus(DeliveryStatus status){
        this.status = status;
        this.deliveryTime = LocalDateTime.now();
    }

    public LocalDateTime getDeliveryTime(){
        return this.deliveryTime;
    }

}
