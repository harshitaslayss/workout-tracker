package com.example.workoutmanager.entity;


import com.example.workoutmanager.dto.ExerciseDTO;
import jakarta.persistence.*;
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
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @OneToMany
    (mappedBy = "workout",cascade = CascadeType.ALL, orphanRemoval = true)
    public List<WorkoutExercise> exerciseList;

    public int totalDuration;
    @DateTimeFormat
    public LocalDateTime scheduledDateTime;

    @CreationTimestamp
    public LocalDateTime createdDate;
    @UpdateTimestamp
    public LocalDateTime updatedDate;

}
