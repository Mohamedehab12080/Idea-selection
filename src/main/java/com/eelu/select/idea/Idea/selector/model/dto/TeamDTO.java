package com.eelu.select.idea.Idea.selector.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeamDTO {
    private Long id;

    @NotBlank(message = "Team name is required")
    private String teamName;

    @Min(value = 1, message = "Team must have at least 1 member")
    @Max(value = 5, message = "Team cannot have more than 5 members")
    private int numberOfMembers;

    private Long selectedIdeaId;
    private String selectedIdeaTitle;

    @Valid
    @Size(min = 1, message = "At least one team member is required")
    private List<TeamMemberDTO> teamMembers = new ArrayList<>();
}
