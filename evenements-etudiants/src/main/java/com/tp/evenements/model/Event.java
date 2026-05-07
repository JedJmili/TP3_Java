package com.tp.evenements.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Entité Événement - Représente un événement étudiant
 * (conférence, soirée, atelier, etc.)
 */
@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titleFr;

    @Column(nullable = false)
    private String titleEn;

    @Column(nullable = false)
    private String titleAr;

    @Column(length = 1000)
    private String descriptionFr;

    @Column(length = 1000)
    private String descriptionEn;

    @Column(length = 1000)
    private String descriptionAr;

    @Column(nullable = false)
    private String category; // CONFERENCE, PARTY, WORKSHOP

    @Column(nullable = false)
    private LocalDate eventDate;

    @Column(nullable = false)
    private String locationFr;

    @Column(nullable = false)
    private String locationEn;

    @Column(nullable = false)
    private String locationAr;

    // Constructeurs
    public Event() {}

    public Event(String titleFr, String titleEn, String titleAr,
                 String descriptionFr, String descriptionEn, String descriptionAr,
                 String category, LocalDate eventDate,
                 String locationFr, String locationEn, String locationAr) {
        this.titleFr = titleFr;
        this.titleEn = titleEn;
        this.titleAr = titleAr;
        this.descriptionFr = descriptionFr;
        this.descriptionEn = descriptionEn;
        this.descriptionAr = descriptionAr;
        this.category = category;
        this.eventDate = eventDate;
        this.locationFr = locationFr;
        this.locationEn = locationEn;
        this.locationAr = locationAr;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitleFr() { return titleFr; }
    public void setTitleFr(String titleFr) { this.titleFr = titleFr; }

    public String getTitleEn() { return titleEn; }
    public void setTitleEn(String titleEn) { this.titleEn = titleEn; }

    public String getTitleAr() { return titleAr; }
    public void setTitleAr(String titleAr) { this.titleAr = titleAr; }

    public String getDescriptionFr() { return descriptionFr; }
    public void setDescriptionFr(String descriptionFr) { this.descriptionFr = descriptionFr; }

    public String getDescriptionEn() { return descriptionEn; }
    public void setDescriptionEn(String descriptionEn) { this.descriptionEn = descriptionEn; }

    public String getDescriptionAr() { return descriptionAr; }
    public void setDescriptionAr(String descriptionAr) { this.descriptionAr = descriptionAr; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalDate getEventDate() { return eventDate; }
    public void setEventDate(LocalDate eventDate) { this.eventDate = eventDate; }

    public String getLocationFr() { return locationFr; }
    public void setLocationFr(String locationFr) { this.locationFr = locationFr; }

    public String getLocationEn() { return locationEn; }
    public void setLocationEn(String locationEn) { this.locationEn = locationEn; }

    public String getLocationAr() { return locationAr; }
    public void setLocationAr(String locationAr) { this.locationAr = locationAr; }

    /**
     * Retourne le titre dans la langue demandée.
     */
    public String getTitle(String lang) {
        return switch (lang) {
            case "en" -> titleEn;
            case "ar" -> titleAr;
            default -> titleFr;
        };
    }

    /**
     * Retourne la description dans la langue demandée.
     */
    public String getDescription(String lang) {
        return switch (lang) {
            case "en" -> descriptionEn;
            case "ar" -> descriptionAr;
            default -> descriptionFr;
        };
    }

    /**
     * Retourne le lieu dans la langue demandée.
     */
    public String getLocation(String lang) {
        return switch (lang) {
            case "en" -> locationEn;
            case "ar" -> locationAr;
            default -> locationFr;
        };
    }
}
