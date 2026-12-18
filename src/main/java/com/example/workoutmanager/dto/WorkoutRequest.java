package com.example.workoutmanager.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.internal.build.AllowSysOut;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkoutRequest {
    @NotNull
    public List<ExerciseDTO> exerciseList;
    public int totalDuration;
    @DateTimeFormat
    public LocalDateTime scheduledDateTime;
}
