package com.eelu.select.idea.Idea.selector.mapper;


import com.eelu.select.idea.Idea.selector.model.dto.ProjectIdeaDTO;
import com.eelu.select.idea.Idea.selector.model.entity.ProjectIdea;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring", uses = {TeamMapper.class})
public interface ProjectIdeaMapper {

    ProjectIdeaMapper INSTANCE = Mappers.getMapper(ProjectIdeaMapper.class);

    @Mapping(source = "maxTeams", target = "maxTeams")
    @Mapping(source = "category", target = "category")
    @Mapping(source = "complexity", target = "complexity")
    ProjectIdeaDTO toDto(ProjectIdea projectIdea);

    @Mapping(source = "maxTeams", target = "maxTeams")
    @Mapping(source = "category", target = "category")
    @Mapping(source = "complexity", target = "complexity")
    ProjectIdea toEntity(ProjectIdeaDTO projectIdeaDTO);

    List<ProjectIdeaDTO> toDtoList(List<ProjectIdea> projectIdeas);

    List<ProjectIdea> toEntityList(List<ProjectIdeaDTO> projectIdeaDTOs);
}