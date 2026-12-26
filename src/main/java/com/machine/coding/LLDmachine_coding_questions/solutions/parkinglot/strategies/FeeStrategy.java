package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.strategies;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.ParkingTicket;

public interface FeeStrategy {
     Double calculateFee(ParkingTicket parkingTicket);
}
