package com.example.workoutmanager.service;

import com.example.workoutmanager.dto.ExerciseRequest;
import com.example.workoutmanager.dto.ExerciseResponse;
import com.example.workoutmanager.entity.Exercise;
import com.example.workoutmanager.repository.ExerciseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExerciseService {
    private final ExerciseRepository exerciseRepository;

    public List<ExerciseResponse> getExercises() {
        return exerciseRepository.findAll().stream().map(exercise -> convertToExerciseResponse(exercise)).toList();

    }

    private ExerciseResponse convertToExerciseResponse(Exercise exercise) {
        ExerciseResponse response= new ExerciseResponse(
                exercise.getId(),
                exercise.getName(),
                exercise.getCategory(),
                exercise.getDescription(),
                exercise.getMuscleGroup(),
                exercise.getDifficulty()
        );

        return response;
    }

    public ExerciseResponse getExercise(Long id) {
        Exercise exercise= exerciseRepository.findById(id).orElseThrow(()-> new RuntimeException("Exercise with the id: "+ id +" not found"));
        return convertToExerciseResponse(exercise);
    }

    public ExerciseResponse addExercise(ExerciseRequest exerciseRequest) {

        //configure constructor
        Exercise exercise= new Exercise(
                exerciseRequest.getName(),
                exerciseRequest.getCategory(),
                exerciseRequest.getDescription(),
                exerciseRequest.getMuscleGroup(),
                exerciseRequest.getDifficulty()
        );
        exerciseRepository.save(exercise);

        return (convertToExerciseResponse(exercise));
    }

    public String deleteExercise(Long id) {
        Exercise exercise= exerciseRepository.findById(id).orElseThrow(()-> new RuntimeException("Exercise with the id: "+ id +" not found"));
        exerciseRepository.deleteById(id);
        return "Exercise with id: "+ id+ " has been deleted.";
    }


    public ExerciseResponse updateExercise(Long id, ExerciseRequest exerciseRequest) {
        Exercise exercise= exerciseRepository.findById(id).orElseThrow(()-> new RuntimeException("Exercise with the id: "+ id +" not found"));
        //configure constructor

        exercise= new Exercise(
                exerciseRequest.getName(),
                exerciseRequest.getCategory(),
                exerciseRequest.getDescription(),
                exerciseRequest.getMuscleGroup(),
                exerciseRequest.getDifficulty()
        );
        exerciseRepository.save(exercise);

        return (convertToExerciseResponse(exercise));
    }
}
