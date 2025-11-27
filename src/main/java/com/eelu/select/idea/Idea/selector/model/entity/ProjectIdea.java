package com.eelu.select.idea.Idea.selector.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
// Add this field to your existing ProjectIdea entity
@Entity
@Table(name = "project_ideas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectIdea {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Column(nullable = false)
    private String title;

    @Column(length = 2000) // Increased length for longer descriptions
    private String description;

    @Builder.Default
    private int maxTeams = 2;

    // Add category field
    private String category; // e.g., "Management System", "Utility", "Tracking System"

    // Add complexity field
    private String complexity; // e.g., "Beginner", "Intermediate", "Advanced"

    @OneToMany(mappedBy = "selectedIdea", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<Team> teams = new ArrayList<>();

    public boolean canAcceptMoreTeams() {
        return teams.size() < maxTeams;
    }
}