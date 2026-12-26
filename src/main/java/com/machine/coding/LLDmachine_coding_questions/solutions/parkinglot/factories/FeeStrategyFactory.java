package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.factories;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.FeeStructure;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.FeeStrategy;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.financial.FlatRate;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.financial.VehicleBased;

public class FeeStrategyFactory {

    public static FeeStrategy  getFeeStrategy(FeeStructure  feeStructure){
        switch (feeStructure){
            case FLAT :
                return new FlatRate();
            case VEHICLE_BASED :
                return new VehicleBased();
            default :
               throw  new RuntimeException("Invalid Strategy Type Try again...");
        }
    }
}
