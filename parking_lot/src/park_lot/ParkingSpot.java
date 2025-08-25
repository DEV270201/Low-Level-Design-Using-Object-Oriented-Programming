package park_lot;

public class ParkingSpot {
    private int price;
    private ParkingSpotSize size;
    private boolean isAvailable;
    private Vehicle vehicle;
    private String spotID;

    ParkingSpot(int price, ParkingSpotSize size, String spotID){
        this.price = price;
        this.size = size;
        this.spotID = spotID;
        this.vehicle = null;
        this.isAvailable = true;
    }

    //park vehicle
    public void parkVehicle(Vehicle vehicle){
        this.vehicle = vehicle;
        this.isAvailable = false;
    }

    //unpark vehicle
    public void unparkVehicle(){
        this.vehicle = null;
        this.isAvailable = true;
    }

    //get spot id
    public String getSpotID(){
        return this.spotID;
    }

    public int getPrice(){
        return this.price;
    }
}
