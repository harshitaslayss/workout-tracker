package com.example.workoutmanager.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkoutResponse {
    public Long id;
    public List<ExerciseDTO> exerciseList;
    public int totalDuration;
    public LocalDateTime scheduledDateTime;
}
