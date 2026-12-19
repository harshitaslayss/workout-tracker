package com.example.workoutmanager.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SetDTO {
    public int reps;
    public int weight;
    public int durationInMins;
}
