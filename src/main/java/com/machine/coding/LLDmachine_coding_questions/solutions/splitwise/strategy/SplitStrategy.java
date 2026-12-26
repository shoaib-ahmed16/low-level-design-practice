package com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.strategy;

import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.entities.Split;
import com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.entities.User;

import java.util.List;

public interface SplitStrategy {
    List<Split> calculateSplits(double totalAmount, User paidBy, List<User> participants, List<Double> splitValues);
}
