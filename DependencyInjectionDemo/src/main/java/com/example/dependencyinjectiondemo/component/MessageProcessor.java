package com.example.dependencyinjectiondemo.component;

import com.example.dependencyinjectiondemo.service.MessageService;
import org.springframework.stereotype.Component;

@Component
public class MessageProcessor {

    private final MessageService messageService;

    // Constructor-based Dependency Injection
    public MessageProcessor(MessageService messageService) {
        this.messageService = messageService;
    }

    public void processMessage() {
        System.out.println("Processing message: " + messageService.getMessage());
    }
}
