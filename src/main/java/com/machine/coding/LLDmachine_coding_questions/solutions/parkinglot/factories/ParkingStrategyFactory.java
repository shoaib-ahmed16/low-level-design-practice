package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.factories;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.ParkingStructure;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.ParkingStrategy;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.financial.FlatRate;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.financial.VehicleBased;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.parking.BestFit;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.parking.FarthestFirst;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.parking.NearestFirst;

public class ParkingStrategyFactory {

    public static ParkingStrategy getParkingStrategy(ParkingStructure feeStructure){
        switch (feeStructure){
            case BEST:
                return new BestFit();
            case FARTHEST:
                return new FarthestFirst();
            case NEAREST:
                return new NearestFirst();
            default :
                throw  new RuntimeException("Invalid Strategy Type Try again...");
        }
    }
}
