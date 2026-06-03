package discipline_machine_backend.dto;

public class FocusPlanRequest {
    private String userEmail;
    private String userName;
    private String goal;
    
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    
    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }
}