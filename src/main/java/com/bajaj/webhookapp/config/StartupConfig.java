package com.bajaj.webhookapp.config;

import com.bajaj.webhookapp.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupConfig implements CommandLineRunner {
    
    @Autowired
    private WebhookService webhookService;
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Application started. Initiating webhook flow...");
        
        // Add a small delay to ensure all beans are properly initialized
        Thread.sleep(2000);
        
        // Start the webhook flow
        webhookService.processWebhookFlow();
    }
}