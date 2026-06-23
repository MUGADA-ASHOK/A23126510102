package com.projects.affordmed.util;
import com.projects.affordmed.dto.DepotResponse;
import com.projects.affordmed.dto.VehicleResponse;
import com.projects.affordmed.logging.Logger;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
@Service
@RequiredArgsConstructor
public class ExternalAPIClient {
    private final RestTemplate restTemplate;
    @Value("${affordmed.token}")
    private String token;
    private static final String VEHICLE_URL =
            "http://4.224.186.213/evaluation-service/vehicles";
    private static final String DEPOT_URL =
            "http://4.224.186.213/evaluation-service/depots";

    public VehicleResponse getVehicles() {

        Logger.log(
                "backend",
                "info",
                "external-api",
                "Calling Vehicles API"
        );

        HttpHeaders headers = new HttpHeaders();

        headers.setBearerAuth(token);

        HttpEntity<String> entity =
                new HttpEntity<>(headers);

        ResponseEntity<VehicleResponse> response =
                restTemplate.exchange(
                        VEHICLE_URL,
                        HttpMethod.GET,
                        entity,
                        VehicleResponse.class
                );

        Logger.log(
                "backend",
                "info",
                "external-api",
                "Vehicles API call successful"
        );

        return response.getBody();
    }
    public DepotResponse getDepots() {

        Logger.log(
                "backend",
                "info",
                "external-api",
                "Calling Depots API"
        );

        HttpHeaders headers = new HttpHeaders();

        headers.setBearerAuth(token);

        HttpEntity<String> entity =
                new HttpEntity<>(headers);

        ResponseEntity<DepotResponse> response =
                restTemplate.exchange(
                        DEPOT_URL,
                        HttpMethod.GET,
                        entity,
                        DepotResponse.class
                );

        Logger.log(
                "backend",
                "info",
                "external-api",
                "Depots API call successful"
        );

        return response.getBody();
    }
}
