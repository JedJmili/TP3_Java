package com.tp.evenements.repository;

import com.tp.evenements.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour l'entité Event.
 * Fournit des méthodes de recherche multilingue.
 */
@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    /**
     * Recherche multilingue : cherche dans les titres et descriptions
     * en français, anglais et arabe.
     */
    @Query("SELECT e FROM Event e WHERE " +
           "LOWER(e.titleFr) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.titleEn) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.titleAr) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.descriptionFr) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.descriptionEn) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.descriptionAr) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Event> searchByKeyword(@Param("keyword") String keyword);

    /**
     * Recherche par catégorie.
     */
    List<Event> findByCategory(String category);

    /**
     * Recherche par mot-clé ET catégorie.
     */
    @Query("SELECT e FROM Event e WHERE " +
           "e.category = :category AND (" +
           "LOWER(e.titleFr) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.titleEn) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.titleAr) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.descriptionFr) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.descriptionEn) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.descriptionAr) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Event> searchByKeywordAndCategory(@Param("keyword") String keyword, @Param("category") String category);
}
