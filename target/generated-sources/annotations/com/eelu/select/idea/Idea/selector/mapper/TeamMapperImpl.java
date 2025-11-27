package com.eelu.select.idea.Idea.selector.mapper;

import com.eelu.select.idea.Idea.selector.model.dto.TeamDTO;
import com.eelu.select.idea.Idea.selector.model.entity.ProjectIdea;
import com.eelu.select.idea.Idea.selector.model.entity.Team;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-26T17:25:55+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.1 (Oracle Corporation)"
)
@Component
public class TeamMapperImpl implements TeamMapper {

    @Autowired
    private TeamMemberMapper teamMemberMapper;

    @Override
    public TeamDTO toDto(Team team) {
        if ( team == null ) {
            return null;
        }

        TeamDTO teamDTO = new TeamDTO();

        teamDTO.setSelectedIdeaId( teamSelectedIdeaId( team ) );
        teamDTO.setSelectedIdeaTitle( teamSelectedIdeaTitle( team ) );
        teamDTO.setId( team.getId() );
        teamDTO.setTeamName( team.getTeamName() );
        teamDTO.setNumberOfMembers( team.getNumberOfMembers() );
        teamDTO.setTeamMembers( teamMemberMapper.toDtoList( team.getTeamMembers() ) );

        return teamDTO;
    }

    @Override
    public Team toEntity(TeamDTO teamDTO) {
        if ( teamDTO == null ) {
            return null;
        }

        Team.TeamBuilder team = Team.builder();

        team.id( teamDTO.getId() );
        team.teamName( teamDTO.getTeamName() );
        team.numberOfMembers( teamDTO.getNumberOfMembers() );
        team.teamMembers( teamMemberMapper.toEntityList( teamDTO.getTeamMembers() ) );

        return team.build();
    }

    @Override
    public List<TeamDTO> toDtoList(List<Team> teams) {
        if ( teams == null ) {
            return null;
        }

        List<TeamDTO> list = new ArrayList<TeamDTO>( teams.size() );
        for ( Team team : teams ) {
            list.add( toDto( team ) );
        }

        return list;
    }

    @Override
    public List<Team> toEntityList(List<TeamDTO> teamDTOs) {
        if ( teamDTOs == null ) {
            return null;
        }

        List<Team> list = new ArrayList<Team>( teamDTOs.size() );
        for ( TeamDTO teamDTO : teamDTOs ) {
            list.add( toEntity( teamDTO ) );
        }

        return list;
    }

    private Long teamSelectedIdeaId(Team team) {
        if ( team == null ) {
            return null;
        }
        ProjectIdea selectedIdea = team.getSelectedIdea();
        if ( selectedIdea == null ) {
            return null;
        }
        Long id = selectedIdea.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String teamSelectedIdeaTitle(Team team) {
        if ( team == null ) {
            return null;
        }
        ProjectIdea selectedIdea = team.getSelectedIdea();
        if ( selectedIdea == null ) {
            return null;
        }
        String title = selectedIdea.getTitle();
        if ( title == null ) {
            return null;
        }
        return title;
    }
}
