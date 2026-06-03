package discipline_machine_backend.service;

import discipline_machine_backend.dto.HabitDTO;
import discipline_machine_backend.entity.Habit;
import discipline_machine_backend.repository.HabitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class HabitService {
    
    @Autowired
    private HabitRepository habitRepository;
    
    public List<HabitDTO> getUserHabits(String userEmail) {
        return habitRepository.findByUserEmail(userEmail)
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public HabitDTO createHabit(String userEmail, String name) {
        Habit habit = new Habit();
        habit.setName(name);
        habit.setUserEmail(userEmail);
        habit.setCompleted(false);
        habit.setStreak(0);
        habit.setTotalCompletions(0);
        
        return convertToDTO(habitRepository.save(habit));
    }
    
    public HabitDTO toggleHabit(Long habitId, String userEmail) {
        Objects.requireNonNull(habitId, "Habit id cannot be null");
        Habit habit = habitRepository.findById(habitId)
            .orElseThrow(() -> new RuntimeException("Habit not found"));
        
        if (!habit.getUserEmail().equals(userEmail)) {
            throw new RuntimeException("Unauthorized");
        }
        
        habit.setCompleted(!habit.isCompleted());
        
        // Update streak logic
        if (habit.isCompleted()) {
            LocalDateTime now = LocalDateTime.now();
            if (habit.getLastCompletedDate() == null || 
                habit.getLastCompletedDate().plusDays(1).toLocalDate().equals(now.toLocalDate())) {
                habit.setStreak(habit.getStreak() + 1);
            } else if (habit.getLastCompletedDate().toLocalDate().equals(now.toLocalDate())) {
                // Already completed today, do nothing
            } else {
                habit.setStreak(1);
            }
            habit.setLastCompletedDate(now);
            habit.setTotalCompletions(habit.getTotalCompletions() + 1);
        } else {
            habit.setStreak(Math.max(0, habit.getStreak() - 1));
        }
        
        return convertToDTO(habitRepository.save(habit));
    }
    
    public void deleteHabit(Long habitId, String userEmail) {
        Objects.requireNonNull(habitId, "Habit id cannot be null");
        Habit habit = habitRepository.findById(habitId)
            .orElseThrow(() -> new RuntimeException("Habit not found"));
        
        if (!habit.getUserEmail().equals(userEmail)) {
            throw new RuntimeException("Unauthorized");
        }
        
        habitRepository.delete(habit);
    }
    
    private HabitDTO convertToDTO(Habit habit) {
        return new HabitDTO(
            habit.getId(),
            habit.getName(),
            habit.isCompleted(),
            habit.getStreak(),
            habit.getTotalCompletions()
        );
    }
}