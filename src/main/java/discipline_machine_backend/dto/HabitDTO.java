package discipline_machine_backend.dto;

public class HabitDTO {
    private Long id;
    private String name;
    private boolean completed;
    private int streak;
    private int totalCompletions;
    
    public HabitDTO() {}
    
    public HabitDTO(Long id, String name, boolean completed, int streak, int totalCompletions) {
        this.id = id;
        this.name = name;
        this.completed = completed;
        this.streak = streak;
        this.totalCompletions = totalCompletions;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    
    public int getStreak() { return streak; }
    public void setStreak(int streak) { this.streak = streak; }
    
    public int getTotalCompletions() { return totalCompletions; }
    public void setTotalCompletions(int totalCompletions) { this.totalCompletions = totalCompletions; }
}