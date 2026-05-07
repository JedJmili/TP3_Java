package com.tp.evenements.config;

import com.tp.evenements.model.Event;
import com.tp.evenements.repository.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

/**
 * Initialise la base de données avec des événements de démonstration.
 * Ces données sont chargées au démarrage de l'application.
 */
@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(EventRepository eventRepository) {
        return args -> {
            // Conférence 1
            eventRepository.save(new Event(
                "Conférence Intelligence Artificielle",
                "Artificial Intelligence Conference",
                "\u0645\u0624\u062A\u0645\u0631 \u0627\u0644\u0630\u0643\u0627\u0621 \u0627\u0644\u0627\u0635\u0637\u0646\u0627\u0639\u064A",
                "Découvrez les dernières avancées en IA et machine learning. Intervenants internationaux et démonstrations en direct.",
                "Discover the latest advances in AI and machine learning. International speakers and live demonstrations.",
                "\u0627\u0643\u062A\u0634\u0641 \u0623\u062D\u062F\u062B \u0627\u0644\u062A\u0637\u0648\u0631\u0627\u062A \u0641\u064A \u0627\u0644\u0630\u0643\u0627\u0621 \u0627\u0644\u0627\u0635\u0637\u0646\u0627\u0639\u064A \u0648\u0627\u0644\u062A\u0639\u0644\u0645 \u0627\u0644\u0622\u0644\u064A. \u0645\u062A\u062D\u062F\u062B\u0648\u0646 \u062F\u0648\u0644\u064A\u0648\u0646 \u0648\u0639\u0631\u0648\u0636 \u062D\u064A\u0629.",
                "CONFERENCE",
                LocalDate.of(2026, 6, 15),
                "Amphithéâtre A - Campus Central",
                "Amphitheater A - Main Campus",
                "\u0627\u0644\u0645\u062F\u0631\u062C A - \u0627\u0644\u062D\u0631\u0645 \u0627\u0644\u0631\u0626\u064A\u0633\u064A"
            ));

            // Conférence 2
            eventRepository.save(new Event(
                "Séminaire Cybersécurité",
                "Cybersecurity Seminar",
                "\u0646\u062F\u0648\u0629 \u0627\u0644\u0623\u0645\u0646 \u0627\u0644\u0633\u064A\u0628\u0631\u0627\u0646\u064A",
                "Apprenez à protéger vos données et comprendre les menaces actuelles. Atelier pratique de pentesting.",
                "Learn to protect your data and understand current threats. Hands-on pentesting workshop.",
                "\u062A\u0639\u0644\u0645 \u062D\u0645\u0627\u064A\u0629 \u0628\u064A\u0627\u0646\u0627\u062A\u0643 \u0648\u0641\u0647\u0645 \u0627\u0644\u062A\u0647\u062F\u064A\u062F\u0627\u062A \u0627\u0644\u062D\u0627\u0644\u064A\u0629. \u0648\u0631\u0634\u0629 \u0639\u0645\u0644\u064A\u0629 \u0644\u0627\u062E\u062A\u0628\u0627\u0631 \u0627\u0644\u0627\u062E\u062A\u0631\u0627\u0642.",
                "CONFERENCE",
                LocalDate.of(2026, 7, 3),
                "Salle B2 - Bâtiment Sciences",
                "Room B2 - Science Building",
                "\u0642\u0627\u0639\u0629 B2 - \u0645\u0628\u0646\u0649 \u0627\u0644\u0639\u0644\u0648\u0645"
            ));

            // Soirée 1
            eventRepository.save(new Event(
                "Soirée d'intégration 2026",
                "Welcome Party 2026",
                "\u062D\u0641\u0644\u0629 \u0627\u0644\u062A\u0631\u062D\u064A\u0628 2026",
                "Grande soirée pour accueillir les nouveaux étudiants. Musique, danse et buffet gratuit !",
                "Big party to welcome new students. Music, dance and free buffet!",
                "\u062D\u0641\u0644\u0629 \u0643\u0628\u064A\u0631\u0629 \u0644\u0644\u062A\u0631\u062D\u064A\u0628 \u0628\u0627\u0644\u0637\u0644\u0627\u0628 \u0627\u0644\u062C\u062F\u062F. \u0645\u0648\u0633\u064A\u0642\u0649 \u0648\u0631\u0642\u0635 \u0648\u0628\u0648\u0641\u064A\u0647 \u0645\u062C\u0627\u0646\u064A!",
                "PARTY",
                LocalDate.of(2026, 9, 20),
                "Hall Principal - Campus",
                "Main Hall - Campus",
                "\u0627\u0644\u0642\u0627\u0639\u0629 \u0627\u0644\u0631\u0626\u064A\u0633\u064A\u0629 - \u0627\u0644\u062D\u0631\u0645 \u0627\u0644\u062C\u0627\u0645\u0639\u064A"
            ));

            // Soirée 2
            eventRepository.save(new Event(
                "Gala de fin d'année",
                "End of Year Gala",
                "\u062D\u0641\u0644 \u0646\u0647\u0627\u064A\u0629 \u0627\u0644\u0633\u0646\u0629",
                "Soirée élégante pour célébrer la fin de l'année universitaire. Dress code : chic.",
                "Elegant evening to celebrate the end of the academic year. Dress code: formal.",
                "\u0633\u0647\u0631\u0629 \u0623\u0646\u064A\u0642\u0629 \u0644\u0644\u0627\u062D\u062A\u0641\u0627\u0644 \u0628\u0646\u0647\u0627\u064A\u0629 \u0627\u0644\u0639\u0627\u0645 \u0627\u0644\u062C\u0627\u0645\u0639\u064A. \u0627\u0644\u0644\u0628\u0627\u0633: \u0631\u0633\u0645\u064A.",
                "PARTY",
                LocalDate.of(2026, 12, 18),
                "Restaurant Le Prestige - Centre-ville",
                "Le Prestige Restaurant - Downtown",
                "\u0645\u0637\u0639\u0645 \u0644\u0648 \u0628\u0631\u0633\u062A\u064A\u062C - \u0648\u0633\u0637 \u0627\u0644\u0645\u062F\u064A\u0646\u0629"
            ));

            // Atelier 1
            eventRepository.save(new Event(
                "Atelier Développement Web",
                "Web Development Workshop",
                "\u0648\u0631\u0634\u0629 \u062A\u0637\u0648\u064A\u0631 \u0627\u0644\u0648\u064A\u0628",
                "Apprenez à créer votre premier site web avec HTML, CSS et JavaScript. Niveau débutant.",
                "Learn to build your first website with HTML, CSS and JavaScript. Beginner level.",
                "\u062A\u0639\u0644\u0645 \u0625\u0646\u0634\u0627\u0621 \u0623\u0648\u0644 \u0645\u0648\u0642\u0639 \u0648\u064A\u0628 \u0628\u0627\u0633\u062A\u062E\u062F\u0627\u0645 HTML \u0648 CSS \u0648 JavaScript. \u0645\u0633\u062A\u0648\u0649 \u0645\u0628\u062A\u062F\u0626.",
                "WORKSHOP",
                LocalDate.of(2026, 5, 25),
                "Labo Informatique C3 - Bâtiment Tech",
                "Computer Lab C3 - Tech Building",
                "\u0645\u062E\u062A\u0628\u0631 \u0627\u0644\u062D\u0627\u0633\u0648\u0628 C3 - \u0645\u0628\u0646\u0649 \u0627\u0644\u062A\u0642\u0646\u064A\u0629"
            ));

            // Atelier 2
            eventRepository.save(new Event(
                "Atelier Git et GitHub",
                "Git and GitHub Workshop",
                "\u0648\u0631\u0634\u0629 Git \u0648 GitHub",
                "Maîtrisez le contrôle de version avec Git. Collaboration et gestion de projets sur GitHub.",
                "Master version control with Git. Collaboration and project management on GitHub.",
                "\u0623\u062A\u0642\u0646 \u0627\u0644\u062A\u062D\u0643\u0645 \u0641\u064A \u0627\u0644\u0625\u0635\u062F\u0627\u0631\u0627\u062A \u0628\u0627\u0633\u062A\u062E\u062F\u0627\u0645 Git. \u0627\u0644\u062A\u0639\u0627\u0648\u0646 \u0648\u0625\u062F\u0627\u0631\u0629 \u0627\u0644\u0645\u0634\u0627\u0631\u064A\u0639 \u0639\u0644\u0649 GitHub.",
                "WORKSHOP",
                LocalDate.of(2026, 6, 8),
                "Labo Informatique C1 - Bâtiment Tech",
                "Computer Lab C1 - Tech Building",
                "\u0645\u062E\u062A\u0628\u0631 \u0627\u0644\u062D\u0627\u0633\u0648\u0628 C1 - \u0645\u0628\u0646\u0649 \u0627\u0644\u062A\u0642\u0646\u064A\u0629"
            ));

            // Conférence 3
            eventRepository.save(new Event(
                "Forum Entrepreneuriat Étudiant",
                "Student Entrepreneurship Forum",
                "\u0645\u0646\u062A\u062F\u0649 \u0631\u064A\u0627\u062F\u0629 \u0627\u0644\u0623\u0639\u0645\u0627\u0644 \u0627\u0644\u0637\u0644\u0627\u0628\u064A",
                "Rencontrez des entrepreneurs, pitchez vos idées et développez votre réseau professionnel.",
                "Meet entrepreneurs, pitch your ideas and develop your professional network.",
                "\u0642\u0627\u0628\u0644 \u0631\u0648\u0627\u062F \u0627\u0644\u0623\u0639\u0645\u0627\u0644\u060C \u0627\u0639\u0631\u0636 \u0623\u0641\u0643\u0627\u0631\u0643 \u0648\u0637\u0648\u0631 \u0634\u0628\u0643\u062A\u0643 \u0627\u0644\u0645\u0647\u0646\u064A\u0629.",
                "CONFERENCE",
                LocalDate.of(2026, 10, 5),
                "Centre de Conférences - Campus Nord",
                "Conference Center - North Campus",
                "\u0645\u0631\u0643\u0632 \u0627\u0644\u0645\u0624\u062A\u0645\u0631\u0627\u062A - \u0627\u0644\u062D\u0631\u0645 \u0627\u0644\u0634\u0645\u0627\u0644\u064A"
            ));

            // Atelier 3
            eventRepository.save(new Event(
                "Hackathon Spring Boot",
                "Spring Boot Hackathon",
                "\u0647\u0627\u0643\u0627\u062B\u0648\u0646 Spring Boot",
                "48h pour développer une application Spring Boot en équipe. Prix pour les 3 meilleures équipes !",
                "48h to build a Spring Boot application as a team. Prizes for top 3 teams!",
                "48 \u0633\u0627\u0639\u0629 \u0644\u062A\u0637\u0648\u064A\u0631 \u062A\u0637\u0628\u064A\u0642 Spring Boot \u0643\u0641\u0631\u064A\u0642. \u062C\u0648\u0627\u0626\u0632 \u0644\u0623\u0641\u0636\u0644 3 \u0641\u0631\u0642!",
                "WORKSHOP",
                LocalDate.of(2026, 11, 15),
                "Espace Coworking - Bâtiment Innovation",
                "Coworking Space - Innovation Building",
                "\u0645\u0633\u0627\u062D\u0629 \u0627\u0644\u0639\u0645\u0644 \u0627\u0644\u0645\u0634\u062A\u0631\u0643 - \u0645\u0628\u0646\u0649 \u0627\u0644\u0627\u0628\u062A\u0643\u0627\u0631"
            ));

            System.out.println("✅ Base de données initialisée avec " + eventRepository.count() + " événements.");
        };
    }
}
