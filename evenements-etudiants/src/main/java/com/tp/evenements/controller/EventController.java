package com.tp.evenements.controller;

import com.tp.evenements.model.Event;
import com.tp.evenements.service.EventService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import java.util.List;
import java.util.Locale;

/**
 * Contrôleur des événements.
 * Gère l'affichage et la recherche des événements.
 * Nécessite une authentification préalable (vérification de session).
 */
@Controller
public class EventController {

    @Autowired
    private EventService eventService;

    /**
     * Affiche la page des événements avec possibilité de recherche.
     * Redirige vers /login si l'utilisateur n'est pas authentifié.
     */
    @GetMapping("/events")
    public String events(@RequestParam(required = false) String keyword,
                         @RequestParam(required = false) String category,
                         HttpSession session,
                         Model model) {

        // Vérification de l'authentification (session)
        if (session.getAttribute("userId") == null) {
            return "redirect:/login";
        }

        // Recherche des événements
        List<Event> events = eventService.search(keyword, category);

        // Déterminer la langue actuelle pour afficher les bons champs
        Locale locale = (Locale) session.getAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME);
        String lang = (locale != null) ? locale.getLanguage() : "fr";

        model.addAttribute("events", events);
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("currentLang", lang);
        model.addAttribute("userName", session.getAttribute("userName"));
        model.addAttribute("isLoggedIn", true);

        return "events";
    }
}
