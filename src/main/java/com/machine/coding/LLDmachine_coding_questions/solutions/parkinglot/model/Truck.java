package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.VehicleSize;
public class Truck extends Vehicle {
    private VehicleSize size = VehicleSize.TRUCK;

    @Override
    public VehicleSize getSize() {
        return this.size;
    }
}
