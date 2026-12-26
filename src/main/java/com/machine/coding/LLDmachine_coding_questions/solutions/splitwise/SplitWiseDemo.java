package com.machine.coding.LLDmachine_coding_questions.solutions.splitwise;

import com.machine.coding.LLDmachine_coding_questions.solutions.parkinglot.model.ParkingLotSystem;
import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.entities.Expense;
import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.entities.Group;
import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.entities.Transaction;
import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.entities.User;
import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.strategy.impl.EqualSplitStrategy;
import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.strategy.impl.ExactSplitStrategy;
import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.strategy.impl.PercentageSplitStrategy;

import java.sql.SQLOutput;
import java.util.*;
import java.util.stream.Collectors;

public class SplitWiseDemo {

    private static  String text = """
        Select the expense splitting method:

        1. Equal Split
        2. Exact Amount
        3. Percentage Split

        Enter your choice:
        """;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("#Welcome to the ZPAY SplitWise");
        boolean zpayActive = true;
        System.out.println("Initialising... the application");
        SplitwiseService service = SplitwiseService.getInstance();
        System.out.println("#WE are Ready to Use the ZPAY SplitWise...");
        while(zpayActive){
            //2. Create users and  groups
            System.out.println("Please enter the number of user you want to add.");
            Integer numOfUser = Integer.parseInt(scanner.nextLine());
            Map<String,User> users = new HashMap<>();

            for(int i =1;i<=numOfUser;i++){
                System.out.println(String.format("Enter the Name of %s User",i));
                String userName = scanner.nextLine();
                System.out.println(String.format("Enter the Email of %s User",i));
                String userEmail = scanner.nextLine();
                User user = service.addUser(userName, userEmail);
                users.put(userName,user);
            }
            sleepCurrentThread();
            System.out.println("Users SuccessFully Added to the Records");

            System.out.println(String.format("Enter the Group Name"));
            String groupName = scanner.nextLine();
            Group friendGroup = service.addGroup(groupName,new ArrayList<>(users.values()));
            System.out.println(String.format("Users added to The Group (%s) successfully",groupName));

            System.out.println(text);
            Integer typeOfExpense =Integer.parseInt(scanner.nextLine());
            if(typeOfExpense==1){
                // 3. Use Case 1: Equal Split
                System.out.println("--- Use Case 1: Equal Splt ---");
                System.out.println("Enter Expense Description:");
                String description = scanner.nextLine();
                System.out.println("Enter Amount Spend:");
                Double amount = Double.parseDouble(scanner.nextLine());
                System.out.println("Enter PaidBy User name:");
                String paidByName = scanner.nextLine();
                service.createExpense(new Expense.ExpenseBuilder()
                        .setDescription(description)
                        .setAmount(amount)
                        .setPaidBy(users.get(paidByName))
                        .setParticipants(new ArrayList<>(users.values()))
                        .setSplitStrategy(new EqualSplitStrategy()));

                users.values().stream()
                        .map(User::getId)
                        .forEach(service::showBalanceSheet);

                // Need to add cleaner for each

            } else if(typeOfExpense==2){
                // 4. Use Case 2: Exact Split
                System.out.println("--- Use Case 2: Exact Split ---");
                System.out.println("Enter Expense Description:");
                String description = scanner.nextLine();
                System.out.println("Enter Amount Spend:");
                Double amount = Double.parseDouble(scanner.nextLine());
                System.out.println("Enter PaidBy User name:");
                String paidByName = scanner.nextLine();
                System.out.println("Enter Users Who need to pay how much (e.g alice:120.00,bob:130:00,david:150:00):");
                String owedBY = scanner.nextLine();
                Map<String, Double> owedAmounts = Arrays.stream(owedBY.split(","))
                        .map(entry -> entry.split(":"))
                        .collect(Collectors.toMap(
                                entry -> entry[0].trim().toLowerCase(),
                                entry -> Double.parseDouble(entry[1].trim())
                        ));
                List<User> owedUsers = users.values().stream()
                        .filter(user -> owedAmounts.containsKey(user.getName().toLowerCase()))
                        .toList();

                List<Double> splitValues = owedUsers.stream()
                        .map(user -> owedAmounts.get(user.getName().toLowerCase()))
                        .toList();
                if(amount != splitValues.stream().reduce(0.0,Double::sum)){
                    new RuntimeException("Enter Invalid Values as Sum of values not equals to enter Spend Amount");
                }
                service.createExpense(new Expense.ExpenseBuilder()
                        .setDescription(description)
                        .setAmount(amount)
                        .setPaidBy(users.get(paidByName))
                        .setParticipants(owedUsers)
                        .setSplitStrategy(new ExactSplitStrategy())
                        .setSplitValues(splitValues));

                users.values().stream()
                        .map(User::getId)
                        .forEach(service::showBalanceSheet);

                // Need to add cleaner for each

            } else if (typeOfExpense==3) {

                // 5. Use Case 3: Percentage Split
                System.out.println("--- Use Case 3: Percentage Split ---");
                System.out.println("Enter Expense Description:");
                String description = scanner.nextLine();
                System.out.println("Enter Amount Spend:");
                Double amount = Double.parseDouble(scanner.nextLine());
                System.out.println("Enter PaidBy User name:");
                String paidByName = scanner.nextLine();
                System.out.println("Enter Users Who need to pay how much % (e.g alice:40.00,bob:20.00,david:40.00):");
                String owedBY = scanner.nextLine();

                Map<String, Double> owedAmounts = Arrays.stream(owedBY.split(","))
                        .map(entry -> entry.split(":"))
                        .collect(Collectors.toMap(
                                entry -> entry[0].trim().toLowerCase(),
                                entry -> Double.parseDouble(entry[1].trim())
                        ));
                List<User> owedUsers = users.values().stream()
                        .filter(user -> owedAmounts.containsKey(user.getName().toLowerCase()))
                        .toList();

                List<Double> splitValues = owedUsers.stream()
                        .map(user -> owedAmounts.get(user.getName().toLowerCase()))
                        .toList();
                if(100.00 != splitValues.stream().reduce(0.0,Double::sum)){
                    new RuntimeException("Enter Invalid Percentage");
                }
                service.createExpense(new Expense.ExpenseBuilder()
                        .setDescription(description)
                        .setAmount(amount)
                        .setPaidBy(users.get(paidByName))
                        .setParticipants(owedUsers)
                        .setSplitStrategy(new PercentageSplitStrategy())
                        .setSplitValues(splitValues)); // 40%, 30%, 30%

                        users.values().stream()
                                .map(User::getId)
                                .forEach(service::showBalanceSheet);

                // Need to add cleaner for each
            }

            // 6. Use Case 4: Simplify Group Debts
            System.out.println("--- Use Case 4: Simplify Group Debts for 'Friends Trip' ---");
            List<Transaction> simplifiedDebts = service.simplifyGroupDebts(friendGroup.getId());
            if (simplifiedDebts.isEmpty()) {
                System.out.println("All debts are settled within the group!");
            } else {
                simplifiedDebts.forEach(System.out::println);
            }
            System.out.println();

            System.out.println("Enter User Name to show BalanceSheet:");
            String paidByName = scanner.nextLine();
            service.showBalanceSheet(users.get(paidByName).getId());

            System.out.println("7. Use Case 5: Partial Settlement");

            System.out.println("From the simplified debts, we see User 1 should pay User 2. Let's say User 1 pays 100.");
            System.out.println("Enter The User 1 Name:");
            String user1 = scanner.nextLine();
            System.out.println("Enter The User 2 Name:");
            String user2 = scanner.nextLine();
            System.out.println("Enter The partial Payable Amount:");
            Double partialPayAmount = Double.parseDouble(scanner.nextLine());
            service.settleUp(users.get(user1).getId(), users.get(user2).getId(), partialPayAmount);

            System.out.println("--- Balances After Partial Settlement ---");
            service.showBalanceSheet(users.get(user1).getId());
            service.showBalanceSheet(users.get(user2).getId());

            System.out.println("--- Exit the System ? Type exit");
            String exit = scanner.nextLine();
            if(exit.equalsIgnoreCase("exit")){
                zpayActive=false;
            }


        }

    }

    private static void sleepCurrentThread() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }


}

