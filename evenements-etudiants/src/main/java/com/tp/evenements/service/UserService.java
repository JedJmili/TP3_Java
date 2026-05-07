package com.tp.evenements.service;

import com.tp.evenements.model.User;
import com.tp.evenements.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Service métier pour la gestion des utilisateurs.
 * Gère l'inscription et la connexion avec validation et hachage du mot de passe.
 */
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // Regex : au moins 8 caractères, 1 majuscule, 1 minuscule, 1 chiffre
    private static final Pattern STRONG_PASSWORD =
            Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$");

    /**
     * Inscrit un nouvel utilisateur après validation.
     * @return null si succès, sinon un code d'erreur.
     */
    public String register(String name, String email, String password, String confirmPassword) {
        // Vérifier que les mots de passe correspondent
        if (!password.equals(confirmPassword)) {
            return "PASSWORD_MISMATCH";
        }

        // Vérifier la force du mot de passe
        if (!STRONG_PASSWORD.matcher(password).matches()) {
            return "WEAK_PASSWORD";
        }

        // Vérifier si l'email existe déjà
        if (userRepository.existsByEmail(email)) {
            return "EMAIL_EXISTS";
        }

        // Hacher le mot de passe et sauvegarder
        String hashedPassword = passwordEncoder.encode(password);
        User user = new User(name, email, hashedPassword);
        userRepository.save(user);

        return null; // Succès
    }

    /**
     * Authentifie un utilisateur par email et mot de passe.
     * @return L'utilisateur si l'authentification réussit, sinon empty.
     */
    public Optional<User> authenticate(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (passwordEncoder.matches(password, user.getPassword())) {
                return Optional.of(user);
            }
        }

        return Optional.empty();
    }

    /**
     * Recherche un utilisateur par son ID.
     */
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }
}
