package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.VehicleSize;
import lombok.Data;

@Data
public class ParkingSpot implements Comparable<ParkingSpot>, Cloneable{
    private Integer spotId;
    private VehicleSize spotSize;
    private boolean isOccupied = false;

    private Vehicle parkedVehicle;

    public boolean canFitVehicle(Vehicle vehicle){
        return this.spotSize ==vehicle.getSize() && isAvailable();
    }
    public void parkVehicle(Vehicle vehicle){
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
    }
    public void unParkVehicle(){
        this.parkedVehicle = null;
        this.isOccupied = false;
    }

    public boolean isAvailable(){
        return !this.isOccupied;
    }

    @Override
    public int compareTo(ParkingSpot o) {
        return o.spotId.compareTo(this.spotId);
    }
}
