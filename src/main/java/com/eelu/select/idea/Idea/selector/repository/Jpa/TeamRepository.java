package com.eelu.select.idea.Idea.selector.repository.Jpa;

import com.eelu.select.idea.Idea.selector.model.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {

    List<Team> findBySelectedIdeaId(Long ideaId);

    @Query("SELECT COUNT(t) FROM Team t WHERE t.selectedIdea.id = :ideaId")
    int countTeamsByIdeaId(@Param("ideaId") Long ideaId);

    boolean existsByTeamName(String teamName);
}