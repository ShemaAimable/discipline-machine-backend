package discipline_machine_backend.repository;

import discipline_machine_backend.entity.Habit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HabitRepository extends JpaRepository<Habit, Long> {
    List<Habit> findByUserEmail(String userEmail);
    List<Habit> findByUserEmailAndCompleted(String userEmail, boolean completed);
}