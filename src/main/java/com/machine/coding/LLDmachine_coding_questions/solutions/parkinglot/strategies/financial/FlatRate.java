package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.financial;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.ParkingTicket;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies.FeeStrategy;

import java.time.Duration;
import java.time.Instant;

public class FlatRate implements FeeStrategy {
    private final Double RATE_PER_HOUR = 20.0;
    @Override
    public Double calculateFee(ParkingTicket parkingTicket) {
        Instant entryTime = parkingTicket.getEntryTimeStamp();
        Instant exitTime = Instant.now();

        long hours = Duration.between(entryTime, exitTime).toHours();
        return hours * RATE_PER_HOUR;
    }
}
