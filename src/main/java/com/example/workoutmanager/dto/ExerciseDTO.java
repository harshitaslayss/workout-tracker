package com.example.workoutmanager.dto;

import com.example.workoutmanager.entity.Exercise;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExerciseDTO {

    public Long exerciseId;
    public int exerciseSets;
    public List<SetDTO> setList;

}
