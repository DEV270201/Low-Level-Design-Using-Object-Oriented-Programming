package park_lot;

import java.util.Date;
import java.util.UUID;

public class ParkingTicket {
    public String ticketID;
    public ParkingSpot spot;
    public long entryTime;
    public long exitTime;

    ParkingTicket(ParkingSpot spot){
        this.ticketID = UUID.randomUUID().toString();
        this.spot = spot;
        this.entryTime = new Date().getTime();
        this.exitTime = 0;
    }

    public void setExitTime(long exitTime){
        this.exitTime = exitTime;
    }
}
