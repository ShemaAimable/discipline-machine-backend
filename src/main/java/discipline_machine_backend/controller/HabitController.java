package discipline_machine_backend.controller;

import discipline_machine_backend.dto.HabitDTO;
import discipline_machine_backend.service.HabitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/habits")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174", "http://localhost:5175", "http://localhost:5176"})
public class HabitController {
    
    @Autowired
    private HabitService habitService;
    
    @GetMapping("/{userEmail}")
    public ResponseEntity<List<HabitDTO>> getUserHabits(@PathVariable String userEmail) {
        return ResponseEntity.ok(habitService.getUserHabits(userEmail));
    }
    
    @PostMapping("/{userEmail}")
    public ResponseEntity<HabitDTO> createHabit(@PathVariable String userEmail, @RequestBody Map<String, String> request) {
        String name = request.get("name");
        return ResponseEntity.ok(habitService.createHabit(userEmail, name));
    }
    
    @PutMapping("/{habitId}/toggle/{userEmail}")
    public ResponseEntity<HabitDTO> toggleHabit(@PathVariable Long habitId, @PathVariable String userEmail) {
        return ResponseEntity.ok(habitService.toggleHabit(habitId, userEmail));
    }
    
    @DeleteMapping("/{habitId}/{userEmail}")
    public ResponseEntity<?> deleteHabit(@PathVariable Long habitId, @PathVariable String userEmail) {
        habitService.deleteHabit(habitId, userEmail);
        return ResponseEntity.ok().build();
    }
}