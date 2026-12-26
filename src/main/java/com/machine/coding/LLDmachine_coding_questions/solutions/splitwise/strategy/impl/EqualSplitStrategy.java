package com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.strategy.impl;

import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.entities.Split;
import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.entities.User;
import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.strategy.SplitStrategy;

import java.util.ArrayList;
import java.util.List;

public class EqualSplitStrategy implements SplitStrategy {

    @Override
    public List<Split> calculateSplits(double totalAmount, User paidBy, List<User> participants, List<Double> splitValues) {
        List<Split> splits = new ArrayList<>();
        double amountPerPerson = totalAmount / participants.size();
        for(User participant: participants){
            splits.add(new Split(participant, amountPerPerson));
        }
        return splits;
    }
}
