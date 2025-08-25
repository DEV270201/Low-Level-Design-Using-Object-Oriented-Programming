package park_lot;

import java.util.ArrayDeque;
import java.util.UUID;

public class Floor {
    private int floor_no;
    ArrayDeque<TwoWheel> two_spots;
    ArrayDeque<FourWheel> four_spots;

    Floor(int floor_no){
        this.floor_no = floor_no;
        two_spots = new ArrayDeque<>();
        four_spots = new ArrayDeque<>();
    }

    //add spots
    public void addSpot(ParkingSpotSize size){
        if(size == ParkingSpotSize.TWO_WHEELER)
            two_spots.addFirst(new TwoWheel(UUID.randomUUID().toString()));
        else
            four_spots.addFirst(new FourWheel(UUID.randomUUID().toString()));
    }

//    find available spot
    public ParkingSpot findSpot(ParkingSpotSize size){
        if(size == ParkingSpotSize.TWO_WHEELER){
            return two_spots.pollFirst();
        }else{
            return four_spots.pollFirst();
        }
    }
}
