import java.util.UUID;

public class Locker {
    public String id;
    public LockerSize size;
    public Package pack;
    public LockerAvailability availability;

    Locker(LockerSize size){
        this.id = UUID.randomUUID().toString();
        this.size = size;
        this.pack = null;
        this.availability = LockerAvailability.VACANT;
    }

    public String getID(){
        return this.id;
    }

    public LockerSize getLockerSize(){
        return this.size;
    }

    public boolean isAvailable(){
         return this.availability == LockerAvailability.VACANT;
    }

    public void assignPackage(Package pack){
        this.pack = pack;
        this.availability = LockerAvailability.OCCUPIED;
    }

    public Package retrievePackage(){
         if(this.pack == null)
             return null;

         this.availability = LockerAvailability.VACANT;
         return this.pack;
    }

    public boolean emptyLocker(){
        this.pack = null;
        return true;
    }
}
