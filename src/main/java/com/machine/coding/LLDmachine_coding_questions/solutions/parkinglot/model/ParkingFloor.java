package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.VehicleSize;
import lombok.Data;

import java.util.*;

@Data
public class ParkingFloor {
    private Integer floorNumber;
    private Map<String,ParkingSpot> parkingSpotMap = new HashMap<>();

    private boolean isAvailable = true;

    public Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle){
        return parkingSpotMap.entrySet().stream()
                .filter(spot -> spot.getValue().canFitVehicle(vehicle))
                .map(s ->s.getValue()).findFirst();
    }
    public void addSpot(ParkingSpot parkingSpot){
        parkingSpotMap.put(parkingSpot.getSpotId().toString(),parkingSpot);
    }
    public void displayAvailability(){
       List<ParkingSpot> spotList =this.parkingSpotMap.entrySet().stream().map(spot ->spot.getValue()).toList();
       for(ParkingSpot spot : spotList){
           System.out.print(!spot.isOccupied() ? view(spot.getSpotId(),spot.getSpotSize().getValue()) : view(spot.getSpotId(),spot.getParkedVehicle().getVehicleNumber()));
       }
        System.out.println("\n");
    }
    private String view(Integer spotId, String value){
        return spotId + "->"+ value +" ,";
    }
    public void markAvailable(){
        this.isAvailable = true;
    }

    public void markUnavailable(){
        this.isAvailable = false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ParkingFloor)) {
            return false;
        }

        ParkingFloor other = (ParkingFloor) o;
        return floorNumber == other.floorNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(floorNumber);
    }


}
