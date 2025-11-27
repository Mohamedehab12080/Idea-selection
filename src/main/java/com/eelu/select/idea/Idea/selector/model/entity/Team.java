package com.eelu.select.idea.Idea.selector.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "teams")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Team name is required")
    @Column(nullable = false)
    private String teamName;

    @Min(value = 1, message = "Team must have at least 1 member")
    @Max(value = 5, message = "Team cannot have more than 5 members")
    private int numberOfMembers;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_idea_id", nullable = false)
    private ProjectIdea selectedIdea;

    @ElementCollection
    @CollectionTable(name = "team_members", joinColumns = @JoinColumn(name = "team_id"))
    @Builder.Default
    private List<TeamMember> teamMembers = new ArrayList<>();
}