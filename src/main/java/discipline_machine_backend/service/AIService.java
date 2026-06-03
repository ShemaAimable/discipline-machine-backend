package discipline_machine_backend.service;

import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class AIService {
    
    private Random random = new Random();
    
    public String generateFocusPlan(String userName, String goal) {
        String[] morningBlocks = {"6:00 AM - 8:00 AM", "8:00 AM - 10:00 AM", "10:00 AM - 12:00 PM"};
        String[] afternoonBlocks = {"12:00 PM - 2:00 PM", "2:00 PM - 4:00 PM", "4:00 PM - 6:00 PM"};
        String[] eveningBlocks = {"6:00 PM - 8:00 PM", "8:00 PM - 10:00 PM"};
        
        StringBuilder plan = new StringBuilder();
        plan.append("🎯 **FOCUS PLAN FOR ").append(userName.toUpperCase()).append("**\n\n");
        plan.append("📅 **Today's Schedule:**\n");
        plan.append("━".repeat(40)).append("\n\n");
        
        if (goal != null && !goal.isEmpty()) {
            plan.append("🎯 **Your Goal:** ").append(goal).append("\n\n");
        }
        
        plan.append("☀️ **Morning (Focus Time)**\n");
        plan.append("• ").append(morningBlocks[random.nextInt(morningBlocks.length)]).append(" - Deep Work Session\n");
        plan.append("• Take a 15-min break after each session\n\n");
        
        plan.append("🌤️ **Afternoon (Productivity)**\n");
        plan.append("• ").append(afternoonBlocks[random.nextInt(afternoonBlocks.length)]).append(" - Skill Development\n");
        plan.append("• ").append(afternoonBlocks[random.nextInt(afternoonBlocks.length)]).append(" - Project Work\n\n");
        
        plan.append("🌙 **Evening (Review & Rest)**\n");
        plan.append("• ").append(eveningBlocks[random.nextInt(eveningBlocks.length)]).append(" - Review completed tasks\n");
        plan.append("• Plan for tomorrow\n");
        plan.append("• Relax and recharge\n\n");
        
        plan.append("💪 **Motivation:** \"Small daily improvements are the key to staggering long-term results.\"\n");
        plan.append("✅ **Today's Priority:** Complete your most important task first!\n");
        
        return plan.toString();
    }
    
    public String getMotivationalMessage(String userName, String userMessage) {
        String[] messages = {
            "💪 " + userName + ", remember: Discipline is choosing what you want most over what you want now.",
            "🔥 You're doing great! Every small step adds up to massive results.",
            "🎯 Focus on ONE thing at a time. You've got this!",
            "📈 Progress, not perfection. Keep showing up every day.",
            "⚡ Your future self will thank you for the work you do today.",
            "💡 The secret of your future is hidden in your daily routine.",
            "🚀 Don't stop when you're tired. Stop when you're done!",
            "🏆 Winners are not people who never fail, but people who never quit."
        };
        
        String lowerMessage = userMessage.toLowerCase();
        
        if (lowerMessage.contains("distracted") || lowerMessage.contains("focus")) {
            return "🎯 I hear you, " + userName + "! Try the Pomodoro Technique: 25 min work, 5 min break. Start with just ONE task. You can do this!";
        } else if (lowerMessage.contains("tired") || lowerMessage.contains("exhausted")) {
            return "😴 Rest is productive too, " + userName + "! Take a 10-min break, stretch, drink water. Then tackle your most important task for just 15 minutes.";
        } else if (lowerMessage.contains("procrastinate") || lowerMessage.contains("delay")) {
            return "⏰ " + userName + ", the best time to start was yesterday. The second best time is NOW. Take one small action in the next 60 seconds!";
        } else if (lowerMessage.contains("motivation") || lowerMessage.contains("encourage")) {
            return messages[random.nextInt(messages.length)];
        } else {
            return messages[random.nextInt(messages.length)] + " Keep pushing forward, " + userName + "! 💪";
        }
    }
}