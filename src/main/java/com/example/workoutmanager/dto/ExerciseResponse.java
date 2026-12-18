package com.example.workoutmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExerciseResponse {
    public Long id;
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
