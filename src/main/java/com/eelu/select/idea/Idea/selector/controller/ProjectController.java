package com.eelu.select.idea.Idea.selector.controller;

import com.eelu.select.idea.Idea.selector.model.entity.*;
import com.eelu.select.idea.Idea.selector.model.dto.*;
import com.eelu.select.idea.Idea.selector.service.ProjectService;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Controller
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostConstruct
    public void init() {
        projectService.createDefaultAdmin();
    }

    @GetMapping("/")
    public String home(@RequestParam(required = false) String category,
                       @RequestParam(required = false) String complexity,
                       Model model) {
        log.info("Loading home page with filters - category: {}, complexity: {}", category, complexity);

        List<ProjectIdeaDTO> projectIdeas;

        if (category != null && !category.isEmpty()) {
            projectIdeas = projectService.getProjectIdeasByCategory(category);
        } else if (complexity != null && !complexity.isEmpty()) {
            projectIdeas = projectService.getProjectIdeasByComplexity(complexity);
        } else {
            projectIdeas = projectService.getAvailableProjectIdeas();
        }

        model.addAttribute("projectIdeas", projectIdeas);
        model.addAttribute("categories", projectService.getAllCategories());
        model.addAttribute("complexityLevels", projectService.getAllComplexityLevels()); // Make sure this exists
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedComplexity", complexity);

        return "index";
    }

    // Add a method to reset filters
    @GetMapping("/reset")
    public String resetFilters() {
        return "redirect:/";
    }

    // Add to your ProjectController
    @PostMapping("/admin/load-projects")
    public String loadProjects(HttpSession session, RedirectAttributes redirectAttributes) {
        if (!projectService.isAdminAuthenticated(session)) {
            redirectAttributes.addFlashAttribute("error", "Please login as administrator first");
            return "redirect:/admin/login";
        }

        // This will trigger the data loading
        redirectAttributes.addFlashAttribute("successMessage", "Project ideas loaded successfully!");
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/admin/login")
    public String showAdminLoginForm(Model model) {
        model.addAttribute("adminLogin", new AdminLoginDTO());
        return "admin-login";
    }

    @PostMapping("/admin/login")
    public String processAdminLogin(@Valid @ModelAttribute("adminLogin") AdminLoginDTO adminLogin,
                                    BindingResult result,
                                    HttpSession session,
                                    RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "admin-login";
        }

        boolean isValidAdmin = projectService.validateAdmin(adminLogin.getEmail(), adminLogin.getPassword());

        if (isValidAdmin) {
            projectService.setAdminAuthenticated(session, true);
            session.setAttribute("adminEmail", adminLogin.getEmail());
            log.info("Admin logged in successfully: {}", adminLogin.getEmail());
            redirectAttributes.addFlashAttribute("successMessage", "Welcome back, Administrator!");
            return "redirect:/admin/dashboard";
        } else {
            log.warn("Failed admin login attempt for email: {}", adminLogin.getEmail());
            result.rejectValue("email", "error.adminLogin", "Invalid email or password");
            return "admin-login";
        }
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
        if (!projectService.isAdminAuthenticated(session)) {
            redirectAttributes.addFlashAttribute("error", "Please login as administrator first");
            return "redirect:/admin/login";
        }

        log.info("Loading admin dashboard for: {}", session.getAttribute("adminEmail"));
        model.addAttribute("projectIdeas", projectService.getAllProjectIdeas());
        model.addAttribute("teams", projectService.getAllTeams());
        model.addAttribute("adminEmail", session.getAttribute("adminEmail"));
        return "admin-dashboard";
    }

    @GetMapping("/admin/add-idea")
    public String showAddIdeaForm(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
        if (!projectService.isAdminAuthenticated(session)) {
            redirectAttributes.addFlashAttribute("error", "Please login as administrator first");
            return "redirect:/admin/login";
        }

        model.addAttribute("projectIdea", new ProjectIdeaDTO());
        return "add-idea";
    }

    @PostMapping("/admin/add-idea")
    public String addProjectIdea(@Valid @ModelAttribute ProjectIdeaDTO projectIdea,
                                 BindingResult result,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {

        if (!projectService.isAdminAuthenticated(session)) {
            redirectAttributes.addFlashAttribute("error", "Please login as administrator first");
            return "redirect:/admin/login";
        }

        log.info("Processing new project idea: {}", projectIdea.getTitle());

        if (result.hasErrors()) {
            log.warn("Validation errors in project idea: {}", result.getAllErrors());
            return "add-idea";
        }

        try {
            projectService.createProjectIdea(projectIdea);
            redirectAttributes.addFlashAttribute("successMessage", "Project idea added successfully!");
            return "redirect:/admin/dashboard";
        } catch (Exception e) {
            log.error("Error creating project idea: {}", e.getMessage());
            result.rejectValue("title", "error.projectIdea", e.getMessage());
            return "add-idea";
        }
    }

    // Admin Logout
    @GetMapping("/admin/logout")
    public String adminLogout(HttpSession session, RedirectAttributes redirectAttributes) {
        String adminEmail = (String) session.getAttribute("adminEmail");
        projectService.setAdminAuthenticated(session, false);
        session.removeAttribute("adminEmail");
        session.invalidate();
        log.info("Admin logged out: {}", adminEmail);
        redirectAttributes.addFlashAttribute("successMessage", "You have been logged out successfully");
        return "redirect:/admin/login";
    }

    // Redirect old admin URL to login
    @GetMapping("/admin")
    public String redirectToAdminLogin() {
        return "redirect:/admin/login";
    }

    @GetMapping("/register/{ideaId}")
    public String showRegistrationForm(@PathVariable Long ideaId, Model model) {
        log.info("Loading registration form for idea id: {}", ideaId);

        Optional<ProjectIdea> idea = projectService.getProjectIdeaEntityById(ideaId);

        if (idea.isPresent() && idea.get().canAcceptMoreTeams()) {
            TeamDTO team = new TeamDTO();
            team.setNumberOfMembers(1);
            team.setTeamMembers(List.of(new TeamMemberDTO()));

            model.addAttribute("projectIdea", idea.get());
            model.addAttribute("team", team);
            return "registration";
        } else {
            log.warn("Project idea not available for registration: {}", ideaId);
            return "redirect:/?error=idea_not_available";
        }
    }

    @PostMapping("/register/{ideaId}")
    public String registerTeam(@PathVariable Long ideaId,
                               @Valid @ModelAttribute("team") TeamDTO team,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttributes) {

        log.info("Processing team registration for idea id: {}", ideaId);

        Optional<ProjectIdea> idea = projectService.getProjectIdeaEntityById(ideaId);

        if (!idea.isPresent()) {
            log.error("Project idea not found: {}", ideaId);
            return "redirect:/?error=idea_not_found";
        }

        if (!idea.get().canAcceptMoreTeams()) {
            log.warn("Project idea is full: {}", ideaId);
            return "redirect:/?error=idea_full";
        }

        // Validate team members count
        if (team.getTeamMembers().size() != team.getNumberOfMembers()) {
            result.rejectValue("numberOfMembers", "error.team",
                    "Number of team members must match the provided member details");
        }

        // Check if team name is available
        if (!projectService.isTeamNameAvailable(team.getTeamName())) {
            result.rejectValue("teamName", "error.team",
                    "Team name already exists. Please choose a different name.");
        }

        if (result.hasErrors()) {
            log.warn("Validation errors in team registration: {}", result.getAllErrors());
            model.addAttribute("projectIdea", idea.get());
            return "registration";
        }

        try {
            TeamDTO savedTeam = projectService.registerTeam(team, ideaId);
            redirectAttributes.addFlashAttribute("successMessage", "Team registered successfully!");
            return "redirect:/success?teamId=" + savedTeam.getId();
        } catch (Exception e) {
            log.error("Error registering team: {}", e.getMessage());
            model.addAttribute("error", "Registration failed: " + e.getMessage());
            model.addAttribute("projectIdea", idea.get());
            return "registration";
        }
    }

    @GetMapping("/success")
    public String showSuccess(@RequestParam Long teamId, Model model) {
        log.info("Showing success page for team id: {}", teamId);
        model.addAttribute("teamId", teamId);
        return "success";
    }

    @PostMapping("/update-members")
    @ResponseBody
    public String updateTeamMembers(@ModelAttribute TeamDTO team,
                                    @RequestParam int numberOfMembers) {
        log.debug("Updating team members to: {}", numberOfMembers);

        team.setNumberOfMembers(numberOfMembers);

        List<TeamMemberDTO> currentMembers = team.getTeamMembers();
        List<TeamMemberDTO> newMembers = new ArrayList<>();

        for (int i = 0; i < numberOfMembers; i++) {
            if (i < currentMembers.size()) {
                newMembers.add(currentMembers.get(i));
            } else {
                newMembers.add(new TeamMemberDTO());
            }
        }

        team.setTeamMembers(newMembers);

        // Return HTML fragment for team members section
        return generateTeamMembersHtml(team);
    }

    private String generateTeamMembersHtml(TeamDTO team) {
        StringBuilder html = new StringBuilder();
        html.append("<h5>Team Members</h5>");

        for (int i = 0; i < team.getTeamMembers().size(); i++) {
            TeamMemberDTO member = team.getTeamMembers().get(i);
            html.append("<div class=\"member-form mb-3 p-3 border rounded\">")
                    .append("<h6>Member ").append(i + 1).append("</h6>")
                    .append("<div class=\"row\">")
                    .append("<div class=\"col-md-6\">")
                    .append("<label for=\"teamMembers").append(i).append(".name\" class=\"form-label\">Name</label>")
                    .append("<input type=\"text\" class=\"form-control\" name=\"teamMembers[").append(i).append("].name\" ")
                    .append("id=\"teamMembers").append(i).append(".name\" value=\"").append(member.getName() != null ? member.getName() : "").append("\" required>")
                    .append("</div>")
                    .append("<div class=\"col-md-6\">")
                    .append("<label for=\"teamMembers").append(i).append(".studentId\" class=\"form-label\">Student ID</label>")
                    .append("<input type=\"text\" class=\"form-control\" name=\"teamMembers[").append(i).append("].studentId\" ")
                    .append("id=\"teamMembers").append(i).append(".studentId\" value=\"").append(member.getStudentId() != null ? member.getStudentId() : "").append("\" required>")
                    .append("</div>")
                    .append("</div>")
                    .append("</div>");
        }

        return html.toString();
    }
}