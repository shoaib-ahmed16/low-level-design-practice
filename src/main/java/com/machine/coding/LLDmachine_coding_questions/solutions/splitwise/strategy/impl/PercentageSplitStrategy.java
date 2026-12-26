package com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.strategy.impl;

import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.entities.Split;
import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.entities.User;
import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.strategy.SplitStrategy;

import java.util.ArrayList;
import java.util.List;

public class PercentageSplitStrategy implements SplitStrategy {
    @Override
    public List<Split> calculateSplits(double totalAmount, User paidBy, List<User> participants, List<Double> splitValues) {

        if (participants.size() != splitValues.size()) {
            throw new IllegalArgumentException("Number of participants and split values must match.");
        }
        if (Math.abs(splitValues.stream().mapToDouble(Double::doubleValue).sum() - 100) != 0) {
            throw new IllegalArgumentException("Percentage of sum of all should be 100.");
        }
        List<Split> splits = new ArrayList<>();
        for(int i =0;i<participants.size();i++){
            double amountValue = totalAmount * (splitValues.get(i)/100);
            splits.add(new Split(participants.get(i), amountValue));
        }
        return splits;
    }
}
