package com.example.workoutmanager.service;

import com.example.workoutmanager.dto.ExerciseDTO;
import com.example.workoutmanager.dto.SetDTO;
import com.example.workoutmanager.dto.WorkoutRequest;
import com.example.workoutmanager.dto.WorkoutResponse;
import com.example.workoutmanager.entity.Exercise;
import com.example.workoutmanager.entity.ExerciseSet;
import com.example.workoutmanager.entity.Workout;
import com.example.workoutmanager.entity.WorkoutExercise;
import com.example.workoutmanager.repository.ExerciseRepository;
import com.example.workoutmanager.repository.WorkoutRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkoutService {

    private final WorkoutRepository workoutRepository;
    private final ExerciseRepository exerciseRepository;

    public List<WorkoutResponse> getWorkouts() {
        return workoutRepository.findAll().stream().map(workout-> convertToWorkoutResponse(workout)).toList();
    }

    private WorkoutResponse convertToWorkoutResponse(Workout workout) {
        WorkoutResponse response= new WorkoutResponse(
                workout.getId(),
                convertToExerciseDTO(workout.getExerciseList()),
                workout.getTotalDuration(),
                workout.getScheduledDateTime()
        );

        return response;
    }

    private List<ExerciseDTO> convertToExerciseDTO(List<WorkoutExercise> exerciseList) {
        return exerciseList.stream().map(
                ex-> new ExerciseDTO(
                        ex.getExercise().getId(),
                        ex.getExerciseSets(),
                        convertToSetDTO(ex.getSets())
                )
        ).toList();
    }

    private List<SetDTO> convertToSetDTO(List<ExerciseSet> sets) {
        return sets.stream().map(
                set-> new SetDTO(
                        set.getReps(),
                        set.getWeight(),
                        set.getDurationInMins()
                )
        ).toList();
    }


    public WorkoutResponse getWorkout(Long id) {
        Workout workout= workoutRepository.findById(id).orElseThrow(()-> new RuntimeException("Workout with the id: "+ id +" not found"));
        return convertToWorkoutResponse(workout);
    }

    public WorkoutResponse addWorkout(WorkoutRequest request) {
        //check constructor
        Workout workout= new Workout();
                workout.setExerciseList(convertToWorkoutExercise(request.getExerciseList(),workout));
                workout.setTotalDuration(request.getTotalDuration());
                workout.setScheduledDateTime(request.getScheduledDateTime());
        Workout savedWorkout =workoutRepository.save(workout);
        return convertToWorkoutResponse(savedWorkout);
    }

    private List<WorkoutExercise> convertToWorkoutExercise(@NotNull List<ExerciseDTO> exerciseList, Workout workout) {
        return exerciseList.stream().map(dto-> {
            Exercise exercise= exerciseRepository.findById(dto.getExerciseId()).orElseThrow(()->new RuntimeException("Exercise Not found with id: " + dto.getExerciseId()));
            WorkoutExercise workoutExercise= new WorkoutExercise();
                    workoutExercise.setWorkout(workout);
                    workoutExercise.setExercise(exercise);
                    workoutExercise.setExerciseSets(dto.getExerciseSets());

                    List<ExerciseSet> sets= dto.getSetList().stream().map(
                            set-> {
                               ExerciseSet exerciseSet= new ExerciseSet();
                               exerciseSet.setWorkoutExercise(workoutExercise);
                               exerciseSet.setWeight(set.getWeight());
                               exerciseSet.setReps(set.getReps());
                               exerciseSet.setDurationInMins(set.getDurationInMins());

                               return exerciseSet;
                            }
                    ).toList();

                    workoutExercise.setSets(sets);
                    return workoutExercise;
        }).toList();
    }



@Transactional
    public WorkoutResponse updateWorkout(Long id, WorkoutRequest request) {
        Workout workout= workoutRepository.findById(id).orElseThrow(()-> new RuntimeException("Workout with the id: "+ id +" not found"));
        workout.getExerciseList().clear();
        workout.getExerciseList().addAll(
                convertToWorkoutExercise(request.getExerciseList(),workout)
        );

                workout.setTotalDuration(request.getTotalDuration());
                workout.setScheduledDateTime(request.getScheduledDateTime());

         workoutRepository.save(workout);

        return convertToWorkoutResponse(workout);
    }

    public String deleteWorkout(Long id){
        Workout workout= workoutRepository.findById(id).orElseThrow(()-> new RuntimeException("Workout with the id: "+ id +" not found"));
        workoutRepository.deleteById(id);
        return "Workout with id: "+ id+ " has been deleted.";
    }
}
