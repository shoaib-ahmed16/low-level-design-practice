package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.ParkingFloor;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.ParkingSpot;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.Vehicle;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface ParkingStrategy {
    Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle);
    default List<ParkingSpot> getParkingSpotList(List<ParkingFloor> floors, Vehicle vehicle){
        return floors.stream()
                .flatMap(floor -> floor.getParkingSpotMap()
                        .values()
                        .stream())
                .filter(ParkingSpot::isAvailable)
                .filter(spot -> spot.getSpotSize() == vehicle.getSize())
                .toList();
    }
}
