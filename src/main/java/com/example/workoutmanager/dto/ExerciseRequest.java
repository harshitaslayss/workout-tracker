package com.example.workoutmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ExerciseRequest {
    @NotBlank
    public String name;
    @NotBlank
    public String category;
    public String description;
    @NotBlank
    public String muscleGroup;
    @NotNull
    public Enum difficulty;
}
