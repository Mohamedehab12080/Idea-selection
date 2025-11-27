package com.eelu.select.idea.Idea.selector.mapper;

import com.eelu.select.idea.Idea.selector.model.dto.TeamMemberDTO;
import com.eelu.select.idea.Idea.selector.model.entity.TeamMember;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-26T17:25:54+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.1 (Oracle Corporation)"
)
@Component
public class TeamMemberMapperImpl implements TeamMemberMapper {

    @Override
    public TeamMemberDTO toDto(TeamMember teamMember) {
        if ( teamMember == null ) {
            return null;
        }

        TeamMemberDTO teamMemberDTO = new TeamMemberDTO();

        teamMemberDTO.setName( teamMember.getName() );
        teamMemberDTO.setStudentId( teamMember.getStudentId() );

        return teamMemberDTO;
    }

    @Override
    public TeamMember toEntity(TeamMemberDTO teamMemberDTO) {
        if ( teamMemberDTO == null ) {
            return null;
        }

        TeamMember teamMember = new TeamMember();

        teamMember.setName( teamMemberDTO.getName() );
        teamMember.setStudentId( teamMemberDTO.getStudentId() );

        return teamMember;
    }

    @Override
    public List<TeamMemberDTO> toDtoList(List<TeamMember> teamMembers) {
        if ( teamMembers == null ) {
            return null;
        }

        List<TeamMemberDTO> list = new ArrayList<TeamMemberDTO>( teamMembers.size() );
        for ( TeamMember teamMember : teamMembers ) {
            list.add( toDto( teamMember ) );
        }

        return list;
    }

    @Override
    public List<TeamMember> toEntityList(List<TeamMemberDTO> teamMemberDTOs) {
        if ( teamMemberDTOs == null ) {
            return null;
        }

        List<TeamMember> list = new ArrayList<TeamMember>( teamMemberDTOs.size() );
        for ( TeamMemberDTO teamMemberDTO : teamMemberDTOs ) {
            list.add( toEntity( teamMemberDTO ) );
        }

        return list;
    }
}
