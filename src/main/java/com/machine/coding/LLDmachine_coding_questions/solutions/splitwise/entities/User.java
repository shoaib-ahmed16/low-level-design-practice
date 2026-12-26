package com.machine.coding.LLDmachine_coding_questions.solutions.splitwise.entities;

import java.util.Objects;
import java.util.UUID;

public class User {

    private final String id;
    private final String name;
    private final String email;
    private final BalanceSheet balanceSheet;

    public User(String name, String email) {
        this.id = UUID.randomUUID().toString();;
        this.name = name;
        this.email = email;
        this.balanceSheet = new BalanceSheet(this);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BalanceSheet getBalanceSheet() {
        return balanceSheet;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;
        User user = (User) obj;
        return Objects.equals(this.name, user.name)
                && Objects.equals(this.email, user.email)
                && Objects.equals(this.id, user.id);

    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email);
    }
}

