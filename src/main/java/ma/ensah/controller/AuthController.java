package ma.ensah.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import ma.ensah.model.User;
import ma.ensah.service.UserService;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String register(@RequestParam String nom, @RequestParam String prenom, 
                           @RequestParam String email, @RequestParam String password, 
                           @RequestParam String role, Model model) {
        
        userService.register(new User(nom, prenom, email, password, role));
        return "redirect:login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password, 
                        HttpSession session, Model model) {
        
        User user = userService.authenticate(email, password);
        if (user != null) {
            session.setAttribute("user", user);
            return "redirect:listProduits"; // Go to dashboard
        } else {
            model.addAttribute("error", "Email ou mot de passe incorrect");
            return "login"; // Maps to login.jsp
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:login";
    }
}