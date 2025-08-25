package park_lot;

import java.util.ArrayList;
import java.util.Date;
import java.util.Map;

public class ParkingLot {
    public ArrayList<Floor> floors;
    public Map<String, ParkingTicket> activeTickets;
    public static ParkingLot instance;
    private ParkingLot(){
        floors = new ArrayList<>();
    }

    public static ParkingLot getInstance(){
        if(instance == null){
            return new ParkingLot();
        }

        return instance;
    }

    //add floor
    public void addFloor(Floor floor){
        floors.add(floor);
    }

    //park vehicle
    public void parkVehicle(Vehicle vehicle){
        ParkingSpot spot = null;
        for(Floor f: floors){
            spot = f.findSpot(vehicle.type);
            if(spot != null)
                break;
        }

        if(spot != null){
            spot.parkVehicle(vehicle);
            ParkingTicket ticket = new ParkingTicket(spot);
            activeTickets.put(vehicle.license_no, ticket);
            System.out.println(vehicle.license_no + " parked at " + spot.getSpotID());
            return;
        }

        System.out.println("Sorry cannot find a parking spot");
        return;
    }

    double calculatePrice(ParkingTicket ticket){
        ticket.setExitTime(new Date().getTime());
        long duration = ticket.exitTime - ticket.entryTime;
        return (duration / (1000 * 60 * 60)) * ticket.spot.getPrice();
    }

    public void unparkVehicle(Vehicle vehicle){
        ParkingTicket ticket = activeTickets.get(vehicle.license_no);
        if(ticket == null){
            System.out.println("Cannot find a ticket for " + vehicle.license_no);
            return;
        }
        double parkingBill = calculatePrice(ticket);
        System.out.println("Your parking bill is : " + parkingBill);
        ticket.spot.unparkVehicle();
        activeTickets.remove(vehicle.license_no);
    }
}
