package com.example.smart_erp;

import org.springframework.stereotype.Controller; // Redirection ke liye @Controller zaroori hai
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;

    // Constructor: Spring Boot isse UserRepository ko link karta hai
    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        // 1. Database mein username check karo
        Optional<User> user = userRepository.findByUsername(username);

        if (user.isPresent()) {
            // 2. Password match karo
            if (user.get().getPassword().equals(password)) {
                String role = user.get().getRole();

                // 3. Role ke hisaab se sahi dashboard par bhejo
                if (role.equalsIgnoreCase("TEACHER")) {
                    return "redirect:/teacher-dashboard.html";
                } else if (role.equalsIgnoreCase("STUDENT")) {
                    return "redirect:/student-dashboard.html";
                }
            }
        }
        // Agar login galat ho toh wapas login page par error ke saath bhej do
        return "redirect:/index.html?error=invalid";
    }
}
