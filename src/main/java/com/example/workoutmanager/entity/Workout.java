package com.example.workoutmanager.entity;


import com.example.workoutmanager.dto.ExerciseDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name="workout")
@AllArgsConstructor
@NoArgsConstructor
public class Workout {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @NotNull
    public List<ExerciseDTO> exerciseList;
    public int totalDuration;
    @DateTimeFormat
    public LocalDateTime scheduledDateTime;

    @CreationTimestamp
    public LocalDateTime createdDate;
    @UpdateTimestamp
    public LocalDateTime updatedDate;

    public Workout(@NotNull List<ExerciseDTO> exerciseList, int totalDuration, LocalDateTime scheduledDateTime) {
    }
}
