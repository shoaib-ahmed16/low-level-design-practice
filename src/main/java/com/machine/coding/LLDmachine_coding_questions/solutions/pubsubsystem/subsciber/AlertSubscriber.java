package com.machine.coding.LLDmachine_coding_questions.solutions.pubsubsystem.subsciber;

import com.machine.coding.LLDmachine_coding_questions.solutions.pubsubsystem.entity.Message;

public class AlertSubscriber implements Subscriber{

    private final String id;

    public AlertSubscriber(String id) {
        this.id = id;
    }
    @Override
    public String getId() {
        return this.id;
    }

    @Override
    public void onMessage(Message message) {
        System.out.printf("[Subscriber %s] received Alert message '%s'%n", id, message.getPayload());
    }
}
