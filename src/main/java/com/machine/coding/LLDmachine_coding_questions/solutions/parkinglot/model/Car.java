package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.VehicleSize;

public class Car extends Vehicle{
    private VehicleSize size = VehicleSize.CAR;
    @Override
    public VehicleSize getSize() {
        return this.size;
    }
}
