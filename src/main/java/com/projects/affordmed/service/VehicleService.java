package com.projects.affordmed.service;

import com.projects.affordmed.dto.ScheduleResponse;
import com.projects.affordmed.dto.Task;
import com.projects.affordmed.logging.Logger;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class VehicleService {
    public ScheduleResponse solve(List<Task> tasks, int capacity) {
        Logger.log(
                "backend",
                "info",
                "service",
                "Knapsack optimization started"
        );
        int n = tasks.size();

        int[][] dp = new int[n + 1][capacity + 1];
        for (int i = 1; i <= n; i++) {
            Task task = tasks.get(i - 1);
            for (int w = 0; w <= capacity; w++) {
                if (task.getDuration() <= w) {
                    dp[i][w] = Math.max(task.getImpact() + dp[i - 1][w - task.getDuration()], dp[i - 1][w]);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        List<Task> selected = new ArrayList<>();
        int w = capacity;
        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                Task task = tasks.get(i - 1);
                selected.add(task);
                w -= task.getDuration();
            }
        }
        Logger.log(
                "backend",
                "info",
                "service",
                "Tasks count : "
                        + tasks.size()
                        + ", Capacity : "
                        + capacity
        );
        Collections.reverse(selected);
        Logger.log(
                "backend",
                "info",
                "service",
                "Knapsack completed. Maximum impact : "
                        + dp[n][capacity]
        );
        return new ScheduleResponse(capacity, dp[n][capacity], selected
        );
    }
}