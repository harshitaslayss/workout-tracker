package com.example.workoutmanager.dto;

import com.example.workoutmanager.entity.Exercise;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class ExerciseDTO {

    public Exercise exercise;

    public int totalSets;
    public List<SetDTO> setList;

}
