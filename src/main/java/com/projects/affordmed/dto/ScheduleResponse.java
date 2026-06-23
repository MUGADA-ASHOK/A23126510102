package com.projects.affordmed.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;
@Data
@AllArgsConstructor
public class ScheduleResponse {
    private int mechanicHours;
    private int totalImpact;
    private List<Task> selectedTasks;
}
