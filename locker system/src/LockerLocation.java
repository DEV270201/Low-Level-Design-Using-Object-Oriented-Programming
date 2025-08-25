import java.util.ArrayList;
import java.util.HashMap;

public class LockerLocation {
    public String id;
    public HashMap<String,Locker> lockers;
    public int latitude;
    public int longitude;

    LockerLocation(int latitude, int longitude){
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public Locker addLocker(Locker locker){
        lockers.put(locker.getID(), locker);
        return locker;
    }

    public Locker getLockerByID(String lockerID){
        if(!this.lockers.containsKey(lockerID)){
            return null;
        }

        return this.lockers.get(lockerID);
    }

    public Locker findAvailableLocker(Package pack){
        for(Locker locker: this.lockers.values()){
            if(locker.isAvailable() && pack.getRequiredSize() == locker.getLockerSize()){
                return locker;
            }
        }

        return null;
    }

    public String getLocationID(){
        return this.id;
    }



}
