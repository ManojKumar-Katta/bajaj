package com.bajaj.webhookapp.dto;

public class WebhookResponse {
    private String webhook;
    private String accessToken;
    private Object challenge; // This could be SQL problem or other challenge
    
    public WebhookResponse() {}
    
    // Getters and Setters
    public String getWebhook() {
        return webhook;
    }
    
    public void setWebhook(String webhook) {
        this.webhook = webhook;
    }
    
    public String getAccessToken() {
        return accessToken;
    }
    
    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
    
    public Object getChallenge() {
        return challenge;
    }
    
    public void setChallenge(Object challenge) {
        this.challenge = challenge;
    }
}