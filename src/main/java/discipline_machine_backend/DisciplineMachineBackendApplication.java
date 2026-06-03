package discipline_machine_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DisciplineMachineBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(DisciplineMachineBackendApplication.class, args);
        System.out.println("🚀 Discipline Machine AI Backend is running on http://localhost:8080");
    }
}