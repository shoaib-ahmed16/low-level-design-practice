package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums;

import lombok.Getter;

@Getter
public enum VehicleSize {
    BIKE("BIKE"),
    CAR("CAR"),
    TRUCK("TRUCK");
    private final String value;
    VehicleSize(String value){
        this.value = value;
    }
}
