package com.eelu.select.idea.Idea.selector.mapper;

import com.eelu.select.idea.Idea.selector.model.dto.TeamDTO;
import com.eelu.select.idea.Idea.selector.model.entity.Team;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring", uses = {TeamMemberMapper.class})
public interface TeamMapper {

    TeamMapper INSTANCE = Mappers.getMapper(TeamMapper.class);

    @Mapping(source = "selectedIdea.id", target = "selectedIdeaId")
    @Mapping(source = "selectedIdea.title", target = "selectedIdeaTitle")
    TeamDTO toDto(Team team);

    @Mapping(target = "selectedIdea", ignore = true)
    Team toEntity(TeamDTO teamDTO);

    List<TeamDTO> toDtoList(List<Team> teams);

    List<Team> toEntityList(List<TeamDTO> teamDTOs);
}