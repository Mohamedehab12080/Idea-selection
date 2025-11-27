// ProjectDataLoader.java
package com.eelu.select.idea.Idea.selector.service;

import com.eelu.select.idea.Idea.selector.model.entity.ProjectIdea;
import com.eelu.select.idea.Idea.selector.repository.Jpa.ProjectIdeaRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Profile("!test") // Don't load data in tests
public class ProjectDataLoader {

    private final ProjectIdeaRepository projectIdeaRepository;

    @PostConstruct
    public void loadProjectIdeas() {
        if (projectIdeaRepository.count() == 0) {
            log.info("Loading default project ideas into database...");

            List<ProjectIdea> ideas = createDefaultProjectIdeas();
            projectIdeaRepository.saveAll(ideas);

            log.info("Successfully loaded {} project ideas", ideas.size());
        } else {
            log.info("Project ideas already exist in database. Skipping data loading.");
        }
    }

    private List<ProjectIdea> createDefaultProjectIdeas() {
        return Arrays.asList(
                // Management Systems (1-13)
                ProjectIdea.builder()
                        .title("Library Management System")
                        .description("A desktop application for managing library books, users, and transactions (borrow/return). " +
                                "Mandatory patterns: Singleton for Database Connection and Logger, Factory for Book Types and User Creation. " +
                                "Additional patterns required: Observer for notifications, Strategy for search algorithms, Decorator for book features.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Intermediate")
                        .build(),

                ProjectIdea.builder()
                        .title("Hotel Reservation System")
                        .description("An application for booking hotel rooms, managing reservations, and customer services. " +
                                "Mandatory patterns: Singleton for Reservation Manager and Payment Processor, Factory for Room Types and Customer Profiles. " +
                                "Additional patterns required: Command for reservation operations, State for room status, Template Method for booking process.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Intermediate")
                        .build(),

                ProjectIdea.builder()
                        .title("Employee Management System")
                        .description("A system for managing employee records, attendance, payroll, and more. " +
                                "Mandatory patterns: Singleton for Payroll System and Database Connection, Factory for Employee Types and Department Creation. " +
                                "Additional patterns required: Observer for payroll notifications, Strategy for salary calculation, Composite for department hierarchy.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Intermediate")
                        .build(),

                ProjectIdea.builder()
                        .title("Inventory Management System")
                        .description("A desktop application for managing products, stock levels, suppliers, and orders. " +
                                "Mandatory patterns: Singleton for Stock Management and Reporting Module, Factory for Product Categories and Supplier Types. " +
                                "Additional patterns required: Observer for low stock alerts, Strategy for pricing, Command for inventory operations.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Intermediate")
                        .build(),

                ProjectIdea.builder()
                        .title("Banking System")
                        .description("A desktop application for managing bank accounts, transactions, customer profiles, and loans. " +
                                "Mandatory patterns: Singleton for Transaction Manager and Authentication System, Factory for Account Types and Loan Types. " +
                                "Additional patterns required: Command for transactions, Observer for account alerts, Strategy for interest calculations.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Advanced")
                        .build(),

                ProjectIdea.builder()
                        .title("E-commerce System")
                        .description("A desktop application for managing product listings, customers, orders, and payments. " +
                                "Mandatory patterns: Singleton for Cart Manager and Payment Gateway, Factory for Product Types and Order Processing. " +
                                "Additional patterns required: Observer for order status, Strategy for discount calculations, Decorator for product features.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Advanced")
                        .build(),

                ProjectIdea.builder()
                        .title("Task Management System")
                        .description("A desktop app for managing tasks, deadlines, and team collaboration. " +
                                "Mandatory patterns: Singleton for Task Manager and Notification System, Factory for Task Types and User Roles. " +
                                "Additional patterns required: Observer for task updates, State for task status, Command for task operations.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Intermediate")
                        .build(),

                ProjectIdea.builder()
                        .title("Student Management System")
                        .description("An application for managing student records, grades, courses, and timetables. " +
                                "Mandatory patterns: Singleton for Course Registration and Grade Processing, Factory for Course Types and Student Types. " +
                                "Additional patterns required: Observer for grade notifications, Strategy for GPA calculation, Composite for course structure.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Intermediate")
                        .build(),

                ProjectIdea.builder()
                        .title("Document Management System")
                        .description("A desktop application for storing and managing digital documents (PDF, Word, Excel, etc.). " +
                                "Mandatory patterns: Singleton for Document Repository and User Access Control, Factory for Document Types and User Roles. " +
                                "Additional patterns required: Observer for document changes, Strategy for search algorithms, Command for document operations.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Intermediate")
                        .build(),

                ProjectIdea.builder()
                        .title("Movie Ticket Booking System")
                        .description("A system for booking movie tickets, managing showtimes, theaters, and user preferences. " +
                                "Mandatory patterns: Singleton for Ticket Booking System and Session Manager, Factory for Movie Types and Theater Locations. " +
                                "Additional patterns required: Observer for seat availability, Strategy for pricing, State for booking status.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Intermediate")
                        .build(),

                ProjectIdea.builder()
                        .title("Restaurant Management System")
                        .description("A system for managing restaurant orders, menu items, reservations, and customer details. " +
                                "Mandatory patterns: Singleton for Order Manager and Payment System, Factory for Menu Item Types and Table Types. " +
                                "Additional patterns required: Observer for order updates, Command for order operations, Strategy for billing.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Intermediate")
                        .build(),

                ProjectIdea.builder()
                        .title("Medical Clinic Management System")
                        .description("A desktop application for managing patient records, doctor schedules, appointments, and medical histories. " +
                                "Mandatory patterns: Singleton for Patient Database and Appointment Scheduling, Factory for Medical Records and Doctor Specializations. " +
                                "Additional patterns required: Observer for appointment reminders, Strategy for scheduling, State for patient status.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Advanced")
                        .build(),

                ProjectIdea.builder()
                        .title("Point of Sale (POS) System")
                        .description("A system for managing sales transactions, product inventory, and customer information for retail stores. " +
                                "Mandatory patterns: Singleton for Sales Transaction Manager and Inventory Manager, Factory for Product Categories and Payment Methods. " +
                                "Additional patterns required: Observer for inventory alerts, Strategy for tax calculations, Command for transaction operations.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Intermediate")
                        .build(),

                // Specialized Systems (14-21)
                ProjectIdea.builder()
                        .title("Weather Monitoring System")
                        .description("A system for tracking and displaying weather data, including temperature, humidity, and forecasts. " +
                                "Mandatory patterns: Singleton for Weather Data Fetcher and User Preferences Manager, Factory for Weather Data Types and Weather Alerts. " +
                                "Additional patterns required: Observer for weather updates, Strategy for data display, Decorator for weather information.")
                        .maxTeams(2)
                        .category("Monitoring System")
                        .complexity("Intermediate")
                        .build(),

                ProjectIdea.builder()
                        .title("Chat Application")
                        .description("A desktop chat application allowing users to send messages, create groups, and manage contacts. " +
                                "Mandatory patterns: Singleton for Chat Session Manager and User Authentication System, Factory for Message Types and Group Types. " +
                                "Additional patterns required: Observer for new messages, Strategy for message formatting, Mediator for chat coordination.")
                        .maxTeams(2)
                        .category("Communication System")
                        .complexity("Advanced")
                        .build(),

                ProjectIdea.builder()
                        .title("Travel Management System")
                        .description("A desktop application to help travel agencies manage flight bookings, hotel reservations, and customer preferences. " +
                                "Mandatory patterns: Singleton for Booking Manager and User Profile Manager, Factory for Travel Packages and Accommodation Types. " +
                                "Additional patterns required: Observer for booking confirmations, Strategy for package recommendations, Composite for travel itineraries.")
                        .maxTeams(2)
                        .category("Management System")
                        .complexity("Advanced")
                        .build(),

                ProjectIdea.builder()
                        .title("News Aggregator System")
                        .description("A system to fetch, categorize, and display news articles from various sources, including search functionality. " +
                                "Mandatory patterns: Singleton for News Data Fetcher and User Settings Manager, Factory for News Categories and News Article Types. " +
                                "Additional patterns required: Observer for new articles, Strategy for content filtering, Decorator for article display.")
                        .maxTeams(2)
                        .category("Content Management")
                        .complexity("Intermediate")
                        .build(),

                ProjectIdea.builder()
                        .title("File Compression Utility")
                        .description("A desktop application for compressing and decompressing files (e.g., ZIP, TAR, RAR). " +
                                "Mandatory patterns: Singleton for Compression Manager and File Handler, Factory for Compression Algorithms and File Types. " +
                                "Additional patterns required: Strategy for compression algorithms, Command for file operations, Template Method for compression process.")
                        .maxTeams(2)
                        .category("Utility")
                        .complexity("Advanced")
                        .build(),

                ProjectIdea.builder()
                        .title("Online Quiz System")
                        .description("A desktop application for creating, taking, and scoring quizzes. " +
                                "Mandatory patterns: Singleton for Quiz Manager and Score Manager, Factory for Question Types and User Roles. " +
                                "Additional patterns required: Strategy for scoring algorithms, Observer for quiz progress, State for quiz status.")
                        .maxTeams(2)
                        .category("Educational")
                        .complexity("Intermediate")
                        .build(),

                ProjectIdea.builder()
                        .title("Fitness Tracker Application")
                        .description("A system for tracking fitness activities, goals, and progress (e.g., workouts, nutrition). " +
                                "Mandatory patterns: Singleton for Activity Tracker and Goal Management System, Factory for Exercise Types and Nutrition Plans. " +
                                "Additional patterns required: Observer for goal progress, Strategy for workout plans, Decorator for activity tracking.")
                        .maxTeams(2)
                        .category("Health & Fitness")
                        .complexity("Intermediate")
                        .build(),

                ProjectIdea.builder()
                        .title("Document Collaboration System")
                        .description("A desktop application allowing multiple users to collaborate on documents in real time. " +
                                "Mandatory patterns: Singleton for Document Locking System and Real-time Update Manager, Factory for Document Types and User Roles. " +
                                "Additional patterns required: Observer for document changes, Command for editing operations, Mediator for user collaboration.")
                        .maxTeams(2)
                        .category("Collaboration")
                        .complexity("Advanced")
                        .build()
        );
    }
}