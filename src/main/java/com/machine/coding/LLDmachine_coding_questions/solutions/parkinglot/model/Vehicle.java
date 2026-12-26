package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.VehicleSize;
import lombok.Data;

@Data
public abstract class Vehicle {
    private String vehicleNumber;

    public abstract VehicleSize getSize();

}
