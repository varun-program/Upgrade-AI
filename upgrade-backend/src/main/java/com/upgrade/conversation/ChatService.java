package com.upgrade.conversation;

import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public String generateResponse(String message) {

        if (message == null || message.isBlank()) {
            return "I'm listening. What would you like to talk about?";
        }

        String text = message.trim();

        if (text.equalsIgnoreCase("hello")) {
            return "Hello. UPGRADE is online. How can I assist you?";
        }

        if (text.toLowerCase().contains("your name")) {
            return "I am UPGRADE, your personal AI companion.";
        }

        return "I understand. Tell me a little more, and we can work through it together.";
    }
}