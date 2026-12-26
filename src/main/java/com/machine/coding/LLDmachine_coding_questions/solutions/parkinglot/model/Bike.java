package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.VehicleSize;

public class Bike extends Vehicle{
    private VehicleSize size = VehicleSize.BIKE;
    @Override
    public VehicleSize getSize() {
        return this.size;
    }
}
