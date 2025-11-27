package com.eelu.select.idea.Idea.selector.model.entity;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeamMember {
    @NotBlank(message = "Member name is required")
    private String name;

    @NotBlank(message = "Member ID is required")
    private String studentId;
}