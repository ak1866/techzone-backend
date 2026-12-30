// 2. src/main/java/techzone/controller/AuthController.java
package techzone.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import techzone.model.User;
import techzone.repository.UserRepository;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserRepository userRepo;

    private static final String ADMIN_EMAIL = "admin@techzone.com";
    private static final String ADMIN_PASSWORD = "admin123";

    public AuthController(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (ADMIN_EMAIL.equalsIgnoreCase(user.getEmail()) || userRepo.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", "Email is already registered!"));
        }

        user.setRole("USER");
        User savedUser = userRepo.save(user);
        savedUser.setPassword(null);
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");

        if (ADMIN_EMAIL.equalsIgnoreCase(email) && ADMIN_PASSWORD.equals(password)) {
            User adminUser = new User();
            adminUser.setId("admin-boss");
            adminUser.setFullName("Boss Admin");
            adminUser.setEmail(ADMIN_EMAIL);
            adminUser.setPhone("0000000000");
            adminUser.setRole("ADMIN");
            return ResponseEntity.ok(adminUser);
        }

        Optional<User> userOpt = userRepo.findByEmail(email);

        if (userOpt.isEmpty() || !userOpt.get().getPassword().equals(password)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid email or password!"));
        }

        User user = userOpt.get();
        user.setPassword(null);
        return ResponseEntity.ok(user);
    }
}
