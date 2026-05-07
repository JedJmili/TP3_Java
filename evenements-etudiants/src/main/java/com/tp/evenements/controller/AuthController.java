package com.tp.evenements.controller;

import com.tp.evenements.model.User;
import com.tp.evenements.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

/**
 * Contrôleur d'authentification.
 * Gère les pages d'inscription, de connexion et de déconnexion.
 */
@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    // ==================== PAGE D'ACCUEIL ====================

    @GetMapping("/")
    public String home(HttpSession session, Model model) {
        addUserToModel(session, model);
        return "redirect:/login";
    }

    // ==================== INSCRIPTION ====================

    @GetMapping("/register")
    public String showRegisterForm(HttpSession session, Model model) {
        // Si déjà connecté, rediriger vers les événements
        if (session.getAttribute("userId") != null) {
            return "redirect:/events";
        }
        addUserToModel(session, model);
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String name,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String confirmPassword,
                           RedirectAttributes redirectAttributes) {

        String error = userService.register(name, email, password, confirmPassword);

        if (error != null) {
            String errorMessage = switch (error) {
                case "PASSWORD_MISMATCH" -> "register.error.password";
                case "WEAK_PASSWORD" -> "register.error.weak";
                case "EMAIL_EXISTS" -> "register.error.email";
                default -> "register.error.email";
            };
            redirectAttributes.addFlashAttribute("error", errorMessage);
            redirectAttributes.addFlashAttribute("name", name);
            redirectAttributes.addFlashAttribute("email", email);
            return "redirect:/register";
        }

        redirectAttributes.addFlashAttribute("success", "register.success");
        return "redirect:/login";
    }

    // ==================== CONNEXION ====================

    @GetMapping("/login")
    public String showLoginForm(HttpSession session, Model model) {
        // Si déjà connecté, rediriger vers les événements
        if (session.getAttribute("userId") != null) {
            return "redirect:/events";
        }
        addUserToModel(session, model);
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {

        Optional<User> userOpt = userService.authenticate(email, password);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // Stocker l'utilisateur dans la session HTTP
            session.setAttribute("userId", user.getId());
            session.setAttribute("userName", user.getName());
            session.setAttribute("userEmail", user.getEmail());
            return "redirect:/events";
        }

        redirectAttributes.addFlashAttribute("error", "login.error");
        return "redirect:/login";
    }

    // ==================== DÉCONNEXION ====================

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    // ==================== UTILITAIRE ====================

    private void addUserToModel(HttpSession session, Model model) {
        if (session.getAttribute("userId") != null) {
            model.addAttribute("userName", session.getAttribute("userName"));
            model.addAttribute("isLoggedIn", true);
        } else {
            model.addAttribute("isLoggedIn", false);
        }
    }
}
