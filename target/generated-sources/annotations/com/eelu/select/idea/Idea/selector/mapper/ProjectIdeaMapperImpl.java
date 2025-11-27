package com.eelu.select.idea.Idea.selector.mapper;

import com.eelu.select.idea.Idea.selector.model.dto.ProjectIdeaDTO;
import com.eelu.select.idea.Idea.selector.model.entity.ProjectIdea;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-26T18:46:51+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.1 (Oracle Corporation)"
)
@Component
public class ProjectIdeaMapperImpl implements ProjectIdeaMapper {

    @Autowired
    private TeamMapper teamMapper;

    @Override
    public ProjectIdeaDTO toDto(ProjectIdea projectIdea) {
        if ( projectIdea == null ) {
            return null;
        }

        ProjectIdeaDTO projectIdeaDTO = new ProjectIdeaDTO();

        projectIdeaDTO.setMaxTeams( projectIdea.getMaxTeams() );
        projectIdeaDTO.setCategory( projectIdea.getCategory() );
        projectIdeaDTO.setComplexity( projectIdea.getComplexity() );
        projectIdeaDTO.setId( projectIdea.getId() );
        projectIdeaDTO.setTitle( projectIdea.getTitle() );
        projectIdeaDTO.setDescription( projectIdea.getDescription() );
        projectIdeaDTO.setTeams( teamMapper.toDtoList( projectIdea.getTeams() ) );

        return projectIdeaDTO;
    }

    @Override
    public ProjectIdea toEntity(ProjectIdeaDTO projectIdeaDTO) {
        if ( projectIdeaDTO == null ) {
            return null;
        }

        ProjectIdea.ProjectIdeaBuilder projectIdea = ProjectIdea.builder();

        projectIdea.maxTeams( projectIdeaDTO.getMaxTeams() );
        projectIdea.category( projectIdeaDTO.getCategory() );
        projectIdea.complexity( projectIdeaDTO.getComplexity() );
        projectIdea.id( projectIdeaDTO.getId() );
        projectIdea.title( projectIdeaDTO.getTitle() );
        projectIdea.description( projectIdeaDTO.getDescription() );
        projectIdea.teams( teamMapper.toEntityList( projectIdeaDTO.getTeams() ) );

        return projectIdea.build();
    }

    @Override
    public List<ProjectIdeaDTO> toDtoList(List<ProjectIdea> projectIdeas) {
        if ( projectIdeas == null ) {
            return null;
        }

        List<ProjectIdeaDTO> list = new ArrayList<ProjectIdeaDTO>( projectIdeas.size() );
        for ( ProjectIdea projectIdea : projectIdeas ) {
            list.add( toDto( projectIdea ) );
        }

        return list;
    }

    @Override
    public List<ProjectIdea> toEntityList(List<ProjectIdeaDTO> projectIdeaDTOs) {
        if ( projectIdeaDTOs == null ) {
            return null;
        }

        List<ProjectIdea> list = new ArrayList<ProjectIdea>( projectIdeaDTOs.size() );
        for ( ProjectIdeaDTO projectIdeaDTO : projectIdeaDTOs ) {
            list.add( toEntity( projectIdeaDTO ) );
        }

        return list;
    }
}
