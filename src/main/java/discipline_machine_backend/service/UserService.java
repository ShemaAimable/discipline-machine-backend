package discipline_machine_backend.service;

import discipline_machine_backend.entity.User;
import discipline_machine_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    // Simple password encoder (without Spring Security)
    private String encodePassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            return password;
        }
    }
    
    private boolean matchesPassword(String rawPassword, String encodedPassword) {
        return encodePassword(rawPassword).equals(encodedPassword);
    }
    
    public User register(String email, String password, String name) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already exists!");
        }
        
        User user = new User();
        user.setEmail(email);
        user.setPassword(encodePassword(password));
        user.setName(name);
        user.setDisciplineScore(0);
        user.setCurrentStreak(0);
        user.setTotalFocusHours(0);
        
        return userRepository.save(user);
    }
    
    public User authenticate(String email, String password) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found!"));
        
        if (!matchesPassword(password, user.getPassword())) {
            throw new RuntimeException("Invalid password!");
        }
        
        return user;
    }
    // Add this method to update discipline score based on habit completion
public void updateDisciplineScore(String email, int habitCompletionRate) {
    User user = getUserByEmail(email);
    // Score based on habit completion (0-100)
    int newScore = Math.min(100, habitCompletionRate);
    user.setDisciplineScore(newScore);
    
    // Update streak if habits are being completed
    if (habitCompletionRate >= 70) {
        user.setCurrentStreak(user.getCurrentStreak() + 1);
    } else if (habitCompletionRate < 30) {
        user.setCurrentStreak(0);
    }
    
    userRepository.save(user);
}
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found!"));
    }
}