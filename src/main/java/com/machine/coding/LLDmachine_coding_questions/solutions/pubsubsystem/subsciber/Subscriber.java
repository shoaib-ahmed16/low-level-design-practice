package com.machine.coding.LLDmachine_coding_questions.solutions.pubsubsystem.subsciber;

import com.machine.coding.LLDmachine_coding_questions.solutions.pubsubsystem.entity.Message;

public interface Subscriber {
    String getId();

    void onMessage(Message message);

}
