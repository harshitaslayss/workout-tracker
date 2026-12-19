package com.example.workoutmanager.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "workoutExercise")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class WorkoutExercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne
    @JoinColumn(name = "workout_id")
    public Workout workout;

    @ManyToOne
    @JoinColumn(name="exercise_id")
    public Exercise exercise;

    private int exerciseSets;

    @OneToMany(mappedBy = "workoutExercise", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExerciseSet> sets;


}
