package com.example.workoutmanager.controller;

import com.example.workoutmanager.dto.WorkoutRequest;
import com.example.workoutmanager.dto.WorkoutResponse;
import com.example.workoutmanager.service.WorkoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/workout")
@RequiredArgsConstructor
public class WorkoutController {

    private final WorkoutService workoutService;

    @GetMapping()
    public ResponseEntity<List<WorkoutResponse>> getWorkouts(){
        return ResponseEntity.ok(workoutService.getWorkouts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkoutResponse> getWorkout(@PathVariable Long id){
        return ResponseEntity.ok(workoutService.getWorkout(id));
    }

    @PostMapping()
    public ResponseEntity<WorkoutResponse> addWorkout(@RequestBody WorkoutRequest request){
        return new ResponseEntity(workoutService.addWorkout(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkoutResponse> updateWorkout(@PathVariable Long id,@RequestBody WorkoutRequest request){
        return ResponseEntity.ok(workoutService.updateWorkout(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteWorkout(@PathVariable Long id) {
        return ResponseEntity.ok(workoutService.deleteWorkout(id));
    }

}
