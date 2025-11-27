package com.eelu.select.idea.Idea.selector.mapper;

import com.eelu.select.idea.Idea.selector.model.dto.TeamMemberDTO;
import com.eelu.select.idea.Idea.selector.model.entity.TeamMember;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TeamMemberMapper {

    TeamMemberMapper INSTANCE = Mappers.getMapper(TeamMemberMapper.class);

    TeamMemberDTO toDto(TeamMember teamMember);

    TeamMember toEntity(TeamMemberDTO teamMemberDTO);

    List<TeamMemberDTO> toDtoList(List<TeamMember> teamMembers);

    List<TeamMember> toEntityList(List<TeamMemberDTO> teamMemberDTOs);
}
