package com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.FeeStructure;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.ParkingStructure;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.enums.VehicleSize;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.factories.FeeStrategyFactory;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.factories.ParkingStrategyFactory;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.factories.VehicleFactory;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.ParkingFloor;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.ParkingLotSystem;
import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.Vehicle;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ParkingLotDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("#Welcome to the XYZ Parking...");
        ParkingLotSystem parkingLotSystem = new ParkingLotSystem();
        System.out.println("#Let Setup Parking System first...");

        System.out.println("Enter a number of floors You want to add: ");
        Integer numberOfFloors = Integer.parseInt(scanner.nextLine());
        Map<VehicleSize,Integer> vehicleSizeIntegerMap = new HashMap<>();

        System.out.println("Enter Number of slot per floor for Bike:" );
        Integer numberOfBikeSlotPerFloor = Integer.parseInt(scanner.nextLine());
        vehicleSizeIntegerMap.put(VehicleSize.BIKE,numberOfBikeSlotPerFloor);

        System.out.println("Enter Number of slot per floor for Car:" );
        Integer numberOfCarSlotPerFloor = Integer.parseInt(scanner.nextLine());
        vehicleSizeIntegerMap.put(VehicleSize.CAR,numberOfCarSlotPerFloor);

        System.out.println("Enter Number of slot per floor for Truck:" );
        Integer numberOTruckSlotPerFloor = Integer.parseInt(scanner.nextLine());
        vehicleSizeIntegerMap.put(VehicleSize.TRUCK,numberOTruckSlotPerFloor);

        System.out.println("Enter Free Strategy (Flat, VehicleBased):" );
        String feeStrategy = scanner.nextLine();
        parkingLotSystem.setFeeStructure(FeeStrategyFactory.getFeeStrategy(
                FeeStructure.valueOf(feeStrategy.toUpperCase())));

        System.out.println("Enter Slot Search Strategy (Best, Fartest, Nearest):" );
        String slotSearchStrategy = scanner.nextLine();
        parkingLotSystem.setParkingStrategy(ParkingStrategyFactory.getParkingStrategy(
                ParkingStructure.valueOf(slotSearchStrategy.toUpperCase())));

        System.out.println("Parking Setting up Initialized, Please wait..." );
        parkingLotSystem.addFloors(numberOfFloors, vehicleSizeIntegerMap);
        System.out.println("Parking Setting up Finished" );



        while (true){
            System.out.println("For Parking Please enter (P) :");
            System.out.println("For UnParking Please enter (E) :");
            System.out.println("To See Available Parking Slots Please enter (Avl) :");
            String input = scanner.nextLine();
            if(input.equalsIgnoreCase("e")){
                System.out.println("Enter ParkingTicker Id :");
                String parkingTicketId = scanner.nextLine();
                System.out.println(String.format("Please Pay the parking Fee :%s (%s)"
                        ,parkingLotSystem.parkingFee(parkingTicketId),"INR"));
            }
            else if(input.equalsIgnoreCase("p")){
                System.out.println("Enter Vehicle Number :");
                String vehicleNumber = scanner.nextLine();
                System.out.println("Enter Vehicle Type (Car/Bike/Truck) :");
                String vehicleType = scanner.nextLine();
                Vehicle  vehicle = VehicleFactory.getVehicle(VehicleSize.valueOf(vehicleType.toUpperCase()));
                vehicle.setVehicleNumber(vehicleNumber);
                System.out.println(parkingLotSystem.parkVehicle(vehicle).toString());
            }
            else if(input.equalsIgnoreCase("avl")){
                for(ParkingFloor floor :parkingLotSystem.getFloors()){
                    floor.displayAvailability();
                }
            }

        }

    }

}
