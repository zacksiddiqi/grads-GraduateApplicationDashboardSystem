package com.capstoneProject.grads.controller.Auth;


import com.capstoneProject.grads.entity.AppUser;
import com.capstoneProject.grads.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    //Constructor injection from the from SecurityConfig
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder){
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String loginPage(){
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(){
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String confirm,
                           Model model) {
        String cleanEmail = email.trim().toLowerCase();
        String error = null;

        //regex to check if input is in valid email format (name@email.com)
        if (!cleanEmail.matches("^[^\\\\s@]+@[^\\\\s@]+\\\\.[^\\\\s@]+$")) {
            error = "Please enter a valid email address";
        } else if (password.length() < 6){
            error = "password must be at least 6 characters";
        } else if (!password.equals(confirm)) {
            error = "passwords must match";
        }

        if (error != null){
            model.addAttribute("error", error);
            model.addAttribute("email", cleanEmail);
            return "register";
        }
        //save credentials to the DB after meeting conditions
        AppUser user = new AppUser(cleanEmail, passwordEncoder.encode(password), "USER");
        appUserRepository.save(user);
        return "redirect:/login?registered";
    }

}
