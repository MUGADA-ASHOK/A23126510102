package com.projects.affordmed.controller;

import com.projects.affordmed.dto.ScheduleResponse;
import com.projects.affordmed.logging.Logger;
import com.projects.affordmed.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ScheduleController {
    private final ScheduleService scheduleService;
    @GetMapping("/schedule")
    public ScheduleResponse getSchedule() {
        Logger.log(
                "backend",
                "info",
                "controller",
                "Schedule generation request received"
        );
        ScheduleResponse response = scheduleService.generateSchedule();
        Logger.log(
                "backend",
                "info",
                "controller",
                "Schedule generated successfully"
        );
        return response;
    }
}
