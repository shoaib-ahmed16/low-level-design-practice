package com.machine.coding.LLDmachine_coding_questions.solutions.pubsubsystem;

import com.machine.coding.LLDmachine_coding_questions.solutions.pubsubsystem.entity.Message;
import com.machine.coding.LLDmachine_coding_questions.solutions.pubsubsystem.entity.Topic;
import com.machine.coding.LLDmachine_coding_questions.solutions.pubsubsystem.subsciber.Subscriber;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class PubSubService {
    private static final PubSubService INSTANCE = new PubSubService();
    private final ExecutorService deliveryExecutor;
    private final Map<String, Topic> topicRegistry;

    public PubSubService(){
        this.topicRegistry = new ConcurrentHashMap<>();
        this.deliveryExecutor = Executors.newCachedThreadPool();;
    }
    public static PubSubService getInstance() {
        return INSTANCE;
    }
    public void createTopic(String topicName) {
        System.out.println("Topic " + topicName + " creation initialized...");
        topicRegistry.putIfAbsent(topicName, new Topic(topicName, deliveryExecutor));
        sleepCurrentThread(1000);
        System.out.println("Topic " + topicName + " created");
    }
    public void subscribe(String topicName, Subscriber subscriber){
        System.out.println("Subscriber '" + subscriber.getId() + "' subscription initialized to the " + topicName);
        Topic topic = topicRegistry.get(topicName);
        if(topic==null)  throw new IllegalArgumentException("Topic not found: " + topicName);
        topic.addSubscriber(subscriber);
        sleepCurrentThread(1000);
        System.out.println("Subscriber '" + subscriber.getId() + "' subscribed to topic: " + topicName);
    }

    public void unSubscriber(String topicName, Subscriber subscriber){
        System.out.println("Subscriber '" + subscriber.getId() + "' unsubscribed initialized for the " + topicName);
        Topic topic = topicRegistry.get(topicName);
        if(topic==null)  throw new IllegalArgumentException("Topic not found: " + topicName);
        topic.removeSubscriber(subscriber);
        sleepCurrentThread(1000);
        System.out.println("Subscriber '" + subscriber.getId() + "' unsubscribed from topic: " + topicName);
    }

    public void publish(String topicName, Message message){
        System.out.println("Publishing message to topic: " + topicName);
        Topic topic = topicRegistry.get(topicName);
        if (topic == null) throw new IllegalArgumentException("Topic not found: " + topicName);
        topic.broadCast(message);
    }

    public void shutdown(){
        System.out.println("PubSubService shutting down...");
        deliveryExecutor.shutdown();
        try{
            if(!deliveryExecutor.awaitTermination(60, TimeUnit.SECONDS)){
                deliveryExecutor.shutdownNow();
            }
        }catch(InterruptedException ie){
            deliveryExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        System.out.println("PubSubService shutdown complete.");
    }

    public void sleepCurrentThread(int sleepTime) {
        try {
            Thread.sleep(sleepTime);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
