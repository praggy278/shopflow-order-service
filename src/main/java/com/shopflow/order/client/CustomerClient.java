package com.shopflow.order.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class CustomerClient {

    private static final Logger log = LoggerFactory.getLogger(CustomerClient.class);

    private final RestTemplate restTemplate;

    @Value("${customer.service.url}")
    private String customerServiceUrl;

    // Explicit constructor injection
    public CustomerClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // Returns true if customer exists in customer-service
    public boolean customerExists(String phoneNumber) {
        String url = customerServiceUrl + "/api/customers/" + phoneNumber;
        try {
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            return response.getStatusCode().is2xxSuccessful();
        } catch (HttpClientErrorException.NotFound e) {
            log.warn("Customer not found for phone: {}", phoneNumber);
            return false;
        } catch (Exception e) {
            log.error("Error calling customer-service for phone {}: {}", phoneNumber, e.getMessage());
            return true; // fail-open: allow order if customer-service is unreachable
        }
    }

    // Returns raw customer JSON string — useful for logging or embedding in response
    public String getCustomerDetails(String phoneNumber) {
        String url = customerServiceUrl + "/api/customers/" + phoneNumber;
        try {
            return restTemplate.getForObject(url, String.class);
        } catch (Exception e) {
            log.error("Could not fetch customer details for {}: {}", phoneNumber, e.getMessage());
            return null;
        }
    }
}