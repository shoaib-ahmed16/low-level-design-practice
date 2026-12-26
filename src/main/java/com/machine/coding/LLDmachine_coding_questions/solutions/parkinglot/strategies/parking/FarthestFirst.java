package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.parking;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.ParkingFloor;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.ParkingSpot;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.Vehicle;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.ParkingStrategy;

import java.util.*;

public class FarthestFirst implements ParkingStrategy {
    @Override
    public Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle) {
        List<ParkingSpot> parkingSpots = getParkingSpotList(floors, vehicle);
        Collections.sort(parkingSpots);
        return Optional.ofNullable(parkingSpots.get(parkingSpots.size()-1));
    }
}
