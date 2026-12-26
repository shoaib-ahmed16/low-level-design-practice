package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums;

public enum FeeStructure {
    FLAT("FLAT"),
    VEHICLE_BASED("VEHICLEBASED");
    private final String value;
    FeeStructure(String value){
        this.value=value;
    }
}
