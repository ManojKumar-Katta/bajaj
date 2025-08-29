package com.bajaj.webhookapp.service;

import com.bajaj.webhookapp.dto.SolutionRequest;
import com.bajaj.webhookapp.dto.WebhookRequest;
import com.bajaj.webhookapp.dto.WebhookResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService {
    
    private static final String WEBHOOK_GENERATION_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    
    @Autowired
    private SqlSolverService sqlSolverService;
    
    private final RestTemplate restTemplate = new RestTemplate();
    
    public void processWebhookFlow() {
        try {
            // Step 1: Generate webhook
            WebhookResponse webhookResponse = generateWebhook();
            
            if (webhookResponse != null && webhookResponse.getWebhook() != null) {
                System.out.println("Webhook generated successfully: " + webhookResponse.getWebhook());
                System.out.println("Access token received: " + (webhookResponse.getAccessToken() != null ? "Yes" : "No"));
                
                // Step 2: Solve SQL problem
                String sqlSolution = sqlSolverService.solveSqlProblem(webhookResponse.getChallenge());
                System.out.println("SQL Solution: " + sqlSolution);
                
                // Step 3: Submit solution
                boolean success = submitSolution(webhookResponse.getWebhook(), sqlSolution, webhookResponse.getAccessToken());
                System.out.println("Solution submitted: " + (success ? "Success" : "Failed"));
            } else {
                System.err.println("Failed to generate webhook");
            }
        } catch (Exception e) {
            System.err.println("Error in webhook flow: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private WebhookResponse generateWebhook() {
        try {
            WebhookRequest request = new WebhookRequest("Katta Manoj Kumar", "22BCE9603", "kattamanojkumar2005@gmail.com");
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            HttpEntity<WebhookRequest> entity = new HttpEntity<>(request, headers);
            
            System.out.println("Sending webhook generation request to: " + WEBHOOK_GENERATION_URL);
            System.out.println("Request payload: " + request.getName() + ", " + request.getRegNo() + ", " + request.getEmail());
            
            ResponseEntity<WebhookResponse> response = restTemplate.exchange(
                WEBHOOK_GENERATION_URL,
                HttpMethod.POST,
                entity,
                WebhookResponse.class
            );
            
            WebhookResponse webhookResponse = response.getBody();
            if (webhookResponse != null) {
                System.out.println("Received webhook response:");
                System.out.println("- Webhook URL: " + webhookResponse.getWebhook());
                System.out.println("- Access Token: " + (webhookResponse.getAccessToken() != null ? webhookResponse.getAccessToken().substring(0, Math.min(20, webhookResponse.getAccessToken().length())) + "..." : "null"));
                System.out.println("- Challenge: " + webhookResponse.getChallenge());
            }
            
            return webhookResponse;
        } catch (Exception e) {
            System.err.println("Error generating webhook: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    private boolean submitSolution(String webhookUrl, String solution, String accessToken) {
        try {
            SolutionRequest solutionRequest = new SolutionRequest(solution);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            if (accessToken != null && !accessToken.isEmpty()) {
                // Use the access token directly as specified in the requirements
                headers.set("Authorization", accessToken);
                System.out.println("Using Authorization header: " + accessToken.substring(0, Math.min(20, accessToken.length())) + "...");
            }
            
            HttpEntity<SolutionRequest> entity = new HttpEntity<>(solutionRequest, headers);
            
            System.out.println("Submitting solution to: " + webhookUrl);
            System.out.println("Solution payload with finalQuery: " + solutionRequest.getFinalQuery());
            
            ResponseEntity<String> response = restTemplate.exchange(
                webhookUrl,
                HttpMethod.POST,
                entity,
                String.class
            );
            
            System.out.println("Solution submission response: " + response.getBody());
            System.out.println("Response status: " + response.getStatusCode());
            return response.getStatusCode().is2xxSuccessful();
        } catch (Exception e) {
            System.err.println("Error submitting solution: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}