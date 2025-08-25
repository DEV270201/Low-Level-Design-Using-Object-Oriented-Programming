package park_lot;

public class Vehicle {
    public String license_no;
    public ParkingSpotSize type;

    Vehicle(String license_no, ParkingSpotSize type){
        this.license_no = license_no;
        this.type = type;
    }
}
