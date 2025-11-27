// ProjectIdeaDTO.java
package com.eelu.select.idea.Idea.selector.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectIdeaDTO {
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    private int maxTeams = 2;

    // Add these missing fields
    private String category;
    private String complexity;

    private List<TeamDTO> teams = new ArrayList<>();

    public boolean canAcceptMoreTeams() {
        return teams.size() < maxTeams;
    }
}