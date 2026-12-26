package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.financial;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.VehicleSize;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.ParkingTicket;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.FeeStrategy;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

public class VehicleBased implements FeeStrategy {
    private static final Map<VehicleSize, Double> HOURLY_RATE = Map.of(
            VehicleSize.BIKE, 20.0,
            VehicleSize.CAR, 40.0,
            VehicleSize.TRUCK, 60.0
    );
    @Override
    public Double calculateFee(ParkingTicket parkingTicket) {
        Instant entryTime = parkingTicket.getEntryTimeStamp();
        Instant exitTime = Instant.now();

        long hours = Duration.between(entryTime, exitTime).toHours();

        return hours * HOURLY_RATE.get(parkingTicket.getVehicle().getSize());
    }
}
