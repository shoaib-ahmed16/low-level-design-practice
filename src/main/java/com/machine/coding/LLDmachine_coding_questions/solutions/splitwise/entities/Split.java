package com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.entities;

public record Split(User user, double amount) {
    public User getUser(){
        return user;
    }
    public double getAmount(){
        return amount;
    }
}
