package com.example.workoutmanager.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;


@Entity
@Table(name="exercise")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Exercise {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @NotBlank
    public String name;
    @NotBlank
    public String category;
    public String description;
    @NotBlank
    public String muscleGroup;
    @NotNull
    public Enum difficulty;

    @CreationTimestamp
    public LocalDateTime createdDateTime;

    @UpdateTimestamp
    public LocalDateTime updateDateTime;

    public Exercise(@NotBlank String name, @NotBlank String category, String description, @NotBlank String muscleGroup, @NotNull Enum difficulty) {
    }
}
