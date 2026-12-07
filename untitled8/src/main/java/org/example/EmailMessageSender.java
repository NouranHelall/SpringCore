package org.example;

import org.springframework.context.annotation.Primary;

@Primary
public class EmailMessageSender implements MessageSender {

    @Override
    public void sendMessage(String message) {
        System.out.println("Email: " + message);
    }

    @Override
    public void sendMessages(String name) {

    }
}