package com.eelu.select.idea.Idea.selector.repository.Jpa;

import com.eelu.select.idea.Idea.selector.model.entity.ProjectIdea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectIdeaRepository extends JpaRepository<ProjectIdea, Long> {

    @Query("SELECT p FROM ProjectIdea p WHERE SIZE(p.teams) < p.maxTeams")
    List<ProjectIdea> findAvailableIdeas();

    @Query("SELECT p FROM ProjectIdea p LEFT JOIN FETCH p.teams WHERE p.id = :id")
    Optional<ProjectIdea> findByIdWithTeams(@Param("id") Long id);

    boolean existsByTitle(String title);

    List<ProjectIdea> findByCategory(String category);

    List<ProjectIdea> findByComplexity(String complexity);

    @Query("SELECT DISTINCT p.category FROM ProjectIdea p WHERE p.category IS NOT NULL")
    List<String> findDistinctCategories();

    @Query("SELECT DISTINCT p.complexity FROM ProjectIdea p WHERE p.complexity IS NOT NULL")
    List<String> findDistinctComplexityLevels();
}