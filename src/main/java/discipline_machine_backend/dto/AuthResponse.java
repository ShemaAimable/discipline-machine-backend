package discipline_machine_backend.dto;

public class AuthResponse {
    private String token;
    private String email;
    private String name;
    private int disciplineScore;
    private int currentStreak;
    
    public AuthResponse(String token, String email, String name, int disciplineScore, int currentStreak) {
        this.token = token;
        this.email = email;
        this.name = name;
        this.disciplineScore = disciplineScore;
        this.currentStreak = currentStreak;
    }
    
    public String getToken() { return token; }
    public String getEmail() { return email; }
    public String getName() { return name; }
    public int getDisciplineScore() { return disciplineScore; }
    public int getCurrentStreak() { return currentStreak; }
}