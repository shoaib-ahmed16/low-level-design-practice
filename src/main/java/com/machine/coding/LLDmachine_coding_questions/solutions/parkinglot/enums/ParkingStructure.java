package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums;

public enum ParkingStructure {
    BEST("BEST"),
    FARTHEST("FARTHEST"),
    NEAREST("NEAREST");
    private  final String value;
    ParkingStructure(String value){
        this.value = value;
    }
}
