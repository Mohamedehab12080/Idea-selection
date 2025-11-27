package com.eelu.select.idea.Idea.selector.service;


import com.eelu.select.idea.Idea.selector.mapper.ProjectIdeaMapper;
import com.eelu.select.idea.Idea.selector.mapper.TeamMapper;
import com.eelu.select.idea.Idea.selector.model.entity.*;
import com.eelu.select.idea.Idea.selector.model.dto.*;
import com.eelu.select.idea.Idea.selector.repository.Jpa.*;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ProjectService {

    private final ProjectIdeaRepository projectIdeaRepository;
    private final TeamRepository teamRepository;
    private final ProjectIdeaMapper projectIdeaMapper;
    private final TeamMapper teamMapper;
    private final AdminRepository adminRepository;

    public boolean validateAdmin(String email, String password) {
        log.info("Validating admin with email: {}", email);
        Optional<Admin> admin = adminRepository.findByEmailAndPassword(email, password);
        return admin.isPresent();
    }

    public List<ProjectIdeaDTO> getProjectIdeasByCategory(String category) {
        log.debug("Fetching project ideas by category: {}", category);
        // You'll need to add this method to your repository
        return projectIdeaMapper.toDtoList(
                projectIdeaRepository.findByCategory(category)
        );
    }

    public List<ProjectIdeaDTO> getProjectIdeasByComplexity(String complexity) {
        log.debug("Fetching project ideas by complexity: {}", complexity);
        // You'll need to add this method to your repository
        return projectIdeaMapper.toDtoList(
                projectIdeaRepository.findByComplexity(complexity)
        );
    }

    public List<String> getAllCategories() {
        return projectIdeaRepository.findDistinctCategories();
    }

    public List<String> getAllComplexityLevels() {
        return Arrays.asList("Beginner", "Intermediate", "Advanced");
    }

    public void createDefaultAdmin() {
        if (adminRepository.count() == 0) {
            Admin defaultAdmin = Admin.builder()
                    .email("admin@eelu.edu.eg")
                    .password("admin123")
                    .name("System Administrator")
                    .build();
            adminRepository.save(defaultAdmin);
            log.info("Default admin created: admin@eelu.edu.eg / admin123");
        }
    }

    public boolean isAdminAuthenticated(HttpSession session) {
        return session.getAttribute("adminAuthenticated") != null &&
                (Boolean) session.getAttribute("adminAuthenticated");
    }

    public void setAdminAuthenticated(HttpSession session, boolean authenticated) {
        session.setAttribute("adminAuthenticated", authenticated);
    }

    @Transactional(readOnly = true)
    public List<ProjectIdeaDTO> getAllProjectIdeas() {
        log.debug("Fetching all project ideas");
        return projectIdeaMapper.toDtoList(projectIdeaRepository.findAll());
    }

    @Transactional(readOnly = true)
    public List<ProjectIdeaDTO> getAvailableProjectIdeas() {
        log.debug("Fetching available project ideas");
        return projectIdeaMapper.toDtoList(projectIdeaRepository.findAvailableIdeas());
    }

    @Transactional(readOnly = true)
    public Optional<ProjectIdeaDTO> getProjectIdeaById(Long id) {
        log.debug("Fetching project idea by id: {}", id);
        return projectIdeaRepository.findById(id)
                .map(projectIdeaMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Optional<ProjectIdea> getProjectIdeaEntityById(Long id) {
        log.debug("Fetching project idea entity by id: {}", id);
        return projectIdeaRepository.findByIdWithTeams(id);
    }

    public TeamDTO registerTeam(TeamDTO teamDTO, Long ideaId) {
        log.debug("Registering team for idea id: {}", ideaId);

        ProjectIdea projectIdea = projectIdeaRepository.findById(ideaId)
                .orElseThrow(() -> new IllegalArgumentException("Project idea not found"));

        if (!projectIdea.canAcceptMoreTeams()) {
            throw new IllegalStateException("Project idea has reached maximum team capacity");
        }

        Team team = teamMapper.toEntity(teamDTO);
        team.setSelectedIdea(projectIdea);

        Team savedTeam = teamRepository.save(team);
        log.info("Team registered successfully: {}", savedTeam.getTeamName());

        return teamMapper.toDto(savedTeam);
    }

    @Transactional(readOnly = true)
    public List<TeamDTO> getAllTeams() {
        log.debug("Fetching all teams");
        return teamMapper.toDtoList(teamRepository.findAll());
    }

    public ProjectIdeaDTO createProjectIdea(ProjectIdeaDTO ideaDTO) {
        log.debug("Creating new project idea: {}", ideaDTO.getTitle());

        if (projectIdeaRepository.existsByTitle(ideaDTO.getTitle())) {
            throw new IllegalArgumentException("Project idea with this title already exists");
        }

        ProjectIdea projectIdea = projectIdeaMapper.toEntity(ideaDTO);
        ProjectIdea savedIdea = projectIdeaRepository.save(projectIdea);
        log.info("Project idea created successfully: {}", savedIdea.getTitle());

        return projectIdeaMapper.toDto(savedIdea);
    }

    @Transactional(readOnly = true)
    public boolean isTeamNameAvailable(String teamName) {
        return !teamRepository.existsByTeamName(teamName);
    }

    @Transactional(readOnly = true)
    public int getTeamCountForIdea(Long ideaId) {
        return teamRepository.countTeamsByIdeaId(ideaId);
    }
}