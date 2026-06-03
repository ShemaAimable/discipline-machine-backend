package discipline_machine_backend.dto;

public class ChatRequest {
    private String userEmail;
    private String userName;
    private String message;
    
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}