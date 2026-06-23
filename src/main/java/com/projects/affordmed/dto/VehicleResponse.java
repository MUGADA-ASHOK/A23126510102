package com.projects.affordmed.dto;

import lombok.Data;

import java.util.List;

@Data
public class VehicleResponse {

    private List<Task> vehicles;
}