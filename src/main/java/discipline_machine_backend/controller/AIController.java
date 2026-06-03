package discipline_machine_backend.controller;

import discipline_machine_backend.dto.FocusPlanRequest;
import discipline_machine_backend.dto.ChatRequest;
import discipline_machine_backend.dto.ChatResponse;
import discipline_machine_backend.service.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174", "http://localhost:5175", "http://localhost:5176"})
public class AIController {
    
    @Autowired
    private AIService aiService;
    
    @PostMapping("/focus-plan")
    public ResponseEntity<String> generateFocusPlan(@RequestBody FocusPlanRequest request) {
        String plan = aiService.generateFocusPlan(request.getUserName(), request.getGoal());
        return ResponseEntity.ok(plan);
    }
    
    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        String reply = aiService.getMotivationalMessage(request.getUserName(), request.getMessage());
        return ResponseEntity.ok(new ChatResponse(reply));
    }
}