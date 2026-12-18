package com.example.workoutmanager.service;

import com.example.workoutmanager.dto.WorkoutRequest;
import com.example.workoutmanager.dto.WorkoutResponse;
import com.example.workoutmanager.entity.Exercise;
import com.example.workoutmanager.entity.Workout;
import com.example.workoutmanager.repository.WorkoutRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class WorkoutService {

    private final WorkoutRepository workoutRepository;

    public List<WorkoutResponse> getWorkouts() {
        return workoutRepository.findAll().stream().map(workout-> convertToWorkoutResponse(workout)).toList();
    }

    private WorkoutResponse convertToWorkoutResponse(Workout workout) {
        WorkoutResponse response= new WorkoutResponse(
                workout.getId(),
                workout.getExerciseList(),
                workout.getTotalDuration(),
                workout.getScheduledDateTime()
        );

        return response;
    }


    public WorkoutResponse getWorkout(Long id) {
        Workout workout= workoutRepository.findById(id).orElseThrow(()-> new RuntimeException("Workout with the id: "+ id +" not found"));
        return convertToWorkoutResponse(workout);
    }

    public WorkoutResponse addWorkout(WorkoutRequest request) {
        //check constructor
        Workout workout= new Workout(
                request.getExerciseList(),
                request.getTotalDuration(),
                request.getScheduledDateTime()
        );
        return convertToWorkoutResponse(workout);
    }


    public WorkoutResponse updateWorkout(Long id, WorkoutRequest request) {
        Workout workout= workoutRepository.findById(id).orElseThrow(()-> new RuntimeException("Workout with the id: "+ id +" not found"));

         workout= new Workout(
                request.getExerciseList(),
                request.getTotalDuration(),
                request.getScheduledDateTime()
        );
         workoutRepository.save(workout);

        return convertToWorkoutResponse(workout);
    }

    public String deleteWorkout(Long id){
        Workout workout= workoutRepository.findById(id).orElseThrow(()-> new RuntimeException("Workout with the id: "+ id +" not found"));
        workoutRepository.deleteById(id);
        return "Workout with id: "+ id+ " has been deleted.";
    }
}
