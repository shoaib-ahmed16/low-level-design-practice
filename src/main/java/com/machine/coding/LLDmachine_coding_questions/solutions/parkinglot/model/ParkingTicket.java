package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model;

import lombok.Data;

import java.time.Instant;

@Data
public class ParkingTicket {

    private ParkingSpot parkingSpot;
    private String ticketId;
    private Instant entryTimeStamp;
    private Instant exitTimeStamp;

    private Vehicle vehicle;

    @Override
    public String toString() {
        return "ParkingTicket{" +
                "parkingSpot=" + parkingSpot +
                ", ticketId='" + ticketId + '\'' +
                ", entryTimeStamp=" + entryTimeStamp +
                ", exitTimeStamp=" + exitTimeStamp +
                ", vehicle=" + vehicle +
                '}';
    }
}
