package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.VehicleSize;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.FeeStrategy;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.ParkingStrategy;
import lombok.Data;

import java.time.Instant;
import java.util.*;

@Data
public class ParkingLotSystem {

    private Integer maxSpots =100;
    private ParkingStrategy parkingStrategy;
    private ParkingLotSystem parkingLotSystem;
    private List<ParkingFloor> floors = new ArrayList<>();
    private Map<String, ParkingTicket> activeTickets = new HashMap<>();
    private FeeStrategy feeStrategy;
//    private Type Field;

    public void addFloors(int numberOfFloors, Map<VehicleSize,Integer> vehicleTypeSpotMap){
        for(int i=1;i<=numberOfFloors ;i++){
            ParkingFloor parkingFloor = new ParkingFloor();
            int countSpotAdded = 1;
            for(Map.Entry<VehicleSize,Integer> spot : vehicleTypeSpotMap.entrySet()){
                for(int s  =1;s<=spot.getValue();s++){
                    if(countSpotAdded <=maxSpots) {
                        ParkingSpot parkingSpot = new ParkingSpot();
                        Integer spotId = i * maxSpots + countSpotAdded;
                        parkingSpot.setSpotId(spotId);
                        parkingSpot.setSpotSize(spot.getKey());
                        parkingFloor.addSpot(parkingSpot);
                        countSpotAdded++;
                    }else {
                        System.out.print(String.format("Already reach the Maximum Spot available per floor. (MaxSpot : %s)",maxSpots));
                    }
                }
            }
            this.floors.add(parkingFloor);
        }
    }

    public void addFloor(ParkingFloor parkingFloor){
        this.floors.add(parkingFloor);
    }
    public Optional<ParkingTicket> parkVehicle(Vehicle vehicle){
        Optional<ParkingSpot> parkingSpot = this.parkingStrategy.findSpot(this.floors, vehicle);
        if(parkingSpot.isPresent()){
            ParkingSpot spot = parkingSpot.get();
            spot.setParkedVehicle(vehicle);
            spot.setOccupied(true);
            String parkingTickerId = vehicle.getVehicleNumber();
            ParkingTicket  parkingTicket = new ParkingTicket();
            parkingTicket.setTicketId(parkingTickerId);
            parkingTicket.setParkingSpot(parkingSpot.get());
            parkingTicket.setVehicle(vehicle);
            parkingTicket.setEntryTimeStamp(Instant.now());
            this.activeTickets.put(parkingTickerId,parkingTicket);
            System.out.print("Vehicle Number: "+vehicle.getVehicleNumber()+" is parked at "+spot.getSpotId());
            return Optional.ofNullable(parkingTicket);
        }else {
            throw new RuntimeException("Parking is full, No More Spot available for Vehicle Type : "+vehicle.getSize());
        }
    }
    public void setFeeStructure(FeeStrategy feeStrategy){
        this.feeStrategy = feeStrategy;
    }

    // No need we can intialise at the time of object building.
    public void setParkingStrategy(ParkingStrategy parkingStrategy){
        this.parkingStrategy = parkingStrategy;
    }
    public void unParkedVehicle(String ticketId){
        this.activeTickets.remove(ticketId);
    }
    public void markFloorUnavailable(ParkingFloor  parkingFloor){
        for(ParkingFloor floor : this.floors){
            if(floor.equals(parkingFloor)){
                floor.markUnavailable();
            }
        }
    }

    public Double parkingFee(String ticketId){
        ParkingTicket parkingTicket = this.getActiveTickets().get(ticketId);
        unParkedVehicle(ticketId);
        parkingTicket.getParkingSpot().unParkVehicle();
        return feeStrategy.calculateFee(parkingTicket);
    }
}
