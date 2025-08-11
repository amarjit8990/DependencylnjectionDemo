package com.example.dependencyinjectiondemo;

import com.example.dependencyinjectiondemo.component.MessageProcessor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DependencyInjectionDemoApplication {

    public static void main(String[] args) {
        // Get ApplicationContext
        ApplicationContext context = SpringApplication.run(DependencyInjectionDemoApplication.class, args);

        // Get Bean from Context and use it
        MessageProcessor processor = context.getBean(MessageProcessor.class);
        processor.processMessage();
    }
}
