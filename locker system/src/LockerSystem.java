import java.time.LocalDateTime;
import java.util.HashMap;

public class LockerSystem {
    public HashMap<String, LockerLocation> locations;
    public HashMap<String, Package> packages;
    public HashMap<String,String> packageToLocker; //package id -> locker id
    public HashMap<String,String> codeToPackage; //code -> lockerid
    public CodeGenerator cg;

    LockerSystem(){
        this.locations = new HashMap<>();
        this.packages = new HashMap<>();
        this.packageToLocker = new HashMap<>();
        this.codeToPackage = new HashMap<>();
        this.cg = new CodeGenerator();
    }

    public LockerLocation addLocation(LockerLocation location){
        locations.put(location.getLocationID(),location);
        return location;
    }

    public boolean deliveryPackage(Package pack, String locationID){

        //check if the location exists
        if(!this.locations.containsKey(locationID)){
            System.out.println("Invalid location");
            return false;
        }

        LockerLocation location = locations.get(locationID);

        //find if there is an available locker
        Locker locker = location.findAvailableLocker(pack);
        if(locker == null){
            System.out.println("No available locker at this position");
            return false;
        }

        //assign the package to the locker
        locker.assignPackage(pack);
//        generated the code
        String code = this.cg.generateCode();
        packageToLocker.put(pack.getPackageID(),locker.getID());
        codeToPackage.put(code,pack.getPackageID());
        //update status of the package
        pack.updateStatus(DeliveryStatus.DELIVERED);
        //send notification to the client
        return true;
    }

    public boolean pickUpPackage(String customerID, String code, String locationID){
        //if the code is valid or not
        if(!codeToPackage.containsKey(code)){
            System.out.println("Invalid Code");
            return false;
        }

        Package pack = packages.get(codeToPackage.get(code));

        if(pack.status != DeliveryStatus.DELIVERED){
            System.out.println("package not delivered!");
            return false;
        }

        if(!pack.customer.getCustomerID().equals(customerID)){
            System.out.println("Not an owner");
            return false;
        }

        if(LocalDateTime.now().isAfter(pack.getDeliveryTime().plusDays(3))){
            System.out.println("Sorry package expired");
            pack.updateStatus(DeliveryStatus.EXPIRED);
            return false;
        }

        LockerLocation location = locations.get(locationID);
        if(location == null){
            System.out.println("Invalid location");
            return false;
        }

        Locker locker = location.getLockerByID(packageToLocker.get(pack.getPackageID()));
        locker.retrievePackage();
        pack.updateStatus(DeliveryStatus.PICKED_UP);
        locker.emptyLocker();
        codeToPackage.remove(code);
        packageToLocker.remove(pack.getPackageID());
        return true;
    }
}
