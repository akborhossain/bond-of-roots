package com.BoR.bond.of.roots.repo;

import com.BoR.bond.of.roots.models.WASAResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import org.springframework.http.*;
import java.util.Base64;

@Repository
public class checkrepo {
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    public checkrepo(RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }
    public WASAResponse getBillDetails(Object requestData) throws Exception {
        // Serialize request data to JSON
        String jsonBody = objectMapper.writeValueAsString(requestData);
        // Create headers with Basic Auth
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String auth = "mtb" + ":" + "mtb@123";
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
        headers.set("Authorization", "Basic " + encodedAuth);

        // Create request entity
        HttpEntity<String> requestEntity = new HttpEntity<>(jsonBody, headers);

        // Send POST request
        ResponseEntity<String> response = restTemplate.exchange(
                "https://192.168.32.131:8080" + "/" +  "WASA/ctgWasa/GetBillDetails",
                HttpMethod.POST,
                requestEntity,
                String.class
        );

        // Deserialize response
        return objectMapper.readValue(response.getBody(), WASAResponse.class);
    }

}
