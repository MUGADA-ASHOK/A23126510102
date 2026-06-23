package com.projects.affordmed.service;

import com.projects.affordmed.dto.DepotResponse;
import com.projects.affordmed.dto.ScheduleResponse;
import com.projects.affordmed.dto.VehicleResponse;
import com.projects.affordmed.logging.Logger;
import com.projects.affordmed.util.ExternalAPIClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ScheduleService {
    private final ExternalAPIClient client;
    private final VehicleService knapsackService;
    public ScheduleResponse generateSchedule() {
        Logger.log(
                "backend",
                "info",
                "service",
                "Starting schedule generation"
        );
        VehicleResponse vehicleResponse = client.getVehicles();
        DepotResponse depotResponse = client.getDepots();
        Logger.log(
                "backend",
                "info",
                "service",
                "Successfully fetched depot and vehicle data"
        );
        int mechanicHours =
                depotResponse.getDepots()
                        .get(0)
                        .getMechanicHours();
        Logger.log(
                "backend",
                "info",
                "service",
                "Mechanic hours available : "
                        + mechanicHours
        );
        ScheduleResponse response = knapsackService.solve(
                        vehicleResponse.getVehicles(),
                        mechanicHours
                );
        Logger.log(
                "backend",
                "info",
                "service",
                "Optimal schedule generated with impact : "
                        + response.getTotalImpact()
        );
        return response;
    }
}
