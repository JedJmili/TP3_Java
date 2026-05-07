package com.tp.evenements.service;

import com.tp.evenements.model.Event;
import com.tp.evenements.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service métier pour la gestion des événements.
 * Fournit la recherche multilingue et le filtrage par catégorie.
 */
@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    /**
     * Retourne tous les événements.
     */
    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    /**
     * Recherche des événements par mot-clé (multilingue).
     */
    public List<Event> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return eventRepository.findAll();
        }
        return eventRepository.searchByKeyword(keyword.trim());
    }

    /**
     * Recherche des événements par mot-clé et catégorie.
     */
    public List<Event> search(String keyword, String category) {
        boolean hasKeyword = keyword != null && !keyword.trim().isEmpty();
        boolean hasCategory = category != null && !category.trim().isEmpty() && !category.equals("ALL");

        if (hasKeyword && hasCategory) {
            return eventRepository.searchByKeywordAndCategory(keyword.trim(), category);
        } else if (hasKeyword) {
            return eventRepository.searchByKeyword(keyword.trim());
        } else if (hasCategory) {
            return eventRepository.findByCategory(category);
        } else {
            return eventRepository.findAll();
        }
    }
}
