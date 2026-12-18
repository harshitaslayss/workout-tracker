package com.example.workoutmanager.controller;

import com.example.workoutmanager.dto.ExerciseRequest;
import com.example.workoutmanager.dto.ExerciseResponse;
import com.example.workoutmanager.entity.Exercise;
import com.example.workoutmanager.repository.ExerciseRepository;
import com.example.workoutmanager.service.ExerciseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(
        "/api/exercise"
)
public class ExerciseController {

    @Autowired
    private ExerciseService exerciseService;

    @GetMapping
    public ResponseEntity<List<ExerciseResponse>> getExercises(){
        return new ResponseEntity<>(exerciseService.getExercises(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExerciseResponse> getExercises(@PathVariable Long id){
        return ResponseEntity.ok(exerciseService.getExercise(id));
    }

    @PostMapping()
    public ResponseEntity<ExerciseResponse> addExercise(@RequestBody ExerciseRequest exerciseRequest){
        return new ResponseEntity<>(exerciseService.addExercise(exerciseRequest),HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExercise(Long id){
        return ResponseEntity.ok(exerciseService.deleteExercise(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExerciseResponse> updateExercise(Long id, @PathVariable ExerciseRequest exerciseRequest){
        return ResponseEntity.ok(exerciseService.updateExercise(id,exerciseRequest));
    }
}
