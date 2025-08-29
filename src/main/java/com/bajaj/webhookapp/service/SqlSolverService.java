package com.bajaj.webhookapp.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
public class SqlSolverService {
    
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    public String solveSqlProblem(Object challenge) {
        try {
            if (challenge == null) {
                System.out.println("No challenge provided, returning the required SQL query");
            } else {
                // Convert challenge to JSON string for analysis
                String challengeJson = objectMapper.writeValueAsString(challenge);
                System.out.println("Challenge received: " + challengeJson);
            }
            
            // Return the specific SQL query as requested
            String solution = """
                SELECT 
                    P.AMOUNT AS SALARY,
                    CONCAT(E.FIRST_NAME, ' ', E.LAST_NAME) AS NAME,
                    TIMESTAMPDIFF(YEAR, E.DOB, CURDATE()) AS AGE,
                    D.DEPARTMENT_NAME
                FROM PAYMENTS P
                JOIN EMPLOYEE E ON P.EMP_ID = E.EMP_ID
                JOIN DEPARTMENT D ON E.DEPARTMENT = D.DEPARTMENT_ID
                WHERE DAY(P.PAYMENT_TIME) <> 1
                ORDER BY P.AMOUNT DESC
                LIMIT 1;""";
            
            System.out.println("Generated SQL solution: " + solution);
            return solution;
            
        } catch (Exception e) {
            System.err.println("Error solving SQL problem: " + e.getMessage());
            e.printStackTrace();
            // Return the required query even if there's an error
            return """
                SELECT 
                    P.AMOUNT AS SALARY,
                    CONCAT(E.FIRST_NAME, ' ', E.LAST_NAME) AS NAME,
                    TIMESTAMPDIFF(YEAR, E.DOB, CURDATE()) AS AGE,
                    D.DEPARTMENT_NAME
                FROM PAYMENTS P
                JOIN EMPLOYEE E ON P.EMP_ID = E.EMP_ID
                JOIN DEPARTMENT D ON E.DEPARTMENT = D.DEPARTMENT_ID
                WHERE DAY(P.PAYMENT_TIME) <> 1
                ORDER BY P.AMOUNT DESC
                LIMIT 1;""";
        }
    }
}