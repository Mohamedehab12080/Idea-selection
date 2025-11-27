package com.eelu.select.idea.Idea.selector.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeamMemberDTO {
    @NotBlank(message = "Member name is required")
    private String name;

    @NotBlank(message = "Member ID is required")
    private String studentId;
}