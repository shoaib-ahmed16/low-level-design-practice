package com.machine.coding.LLDmachine_coding_questions.solutions.pubsubsystem.entity;


import com.machine.coding.LLDmachine_coding_questions.solutions.pubsubsystem.subsciber.Subscriber;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;

public class Topic {

    private final String name;
    private final ExecutorService deliveryExecutor;
    private final Set<Subscriber> subscribers;

    public Topic(String name,ExecutorService deliveryExecutor){
        this.name = name;
        this.deliveryExecutor = deliveryExecutor;
        this.subscribers = new CopyOnWriteArraySet<>();
    }

    public String getName() {
        return name;
    }
    public void addSubscriber(Subscriber subscriber){
        this.subscribers.add(subscriber);
    }
    public void removeSubscriber(Subscriber subscriber){
        this.subscribers.remove(subscriber);
    }

    public void broadCast(Message message){
        subscribers.forEach(subscriber ->
                deliveryExecutor.submit(() -> {
                    try {
                        subscriber.onMessage(message);
                    } catch (Exception e) {
                        System.err.printf(
                                "Error delivering message to subscriber %s: %s%n",
                                subscriber.getId(),
                                e.getMessage()
                        );
                    }
                })
        );
    }
}
