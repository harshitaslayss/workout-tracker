package com.example.workoutmanager.repository;

import com.example.workoutmanager.dto.ExerciseDTO;
import com.example.workoutmanager.entity.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExerciseRepository extends JpaRepository<Exercise,Long> {
}
