package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.factories;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.VehicleSize;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.Bike;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.Car;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.Truck;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.Vehicle;

public class VehicleFactory {
    public static Vehicle getVehicle(VehicleSize type) {

        switch (type) {
            case BIKE:
                return new Bike();
            case CAR:
                return new Car();

            case TRUCK:
                return new Truck();
            default:
                throw new IllegalArgumentException("Invalid vehicle type");
        }
    }
}
