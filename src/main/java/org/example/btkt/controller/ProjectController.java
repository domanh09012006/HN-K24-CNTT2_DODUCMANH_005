package org.example.btkt.controller;

import jakarta.validation.Valid;
import org.example.btkt.entity.Project;
import org.example.btkt.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectRepository projectRepository;

    @GetMapping
    public String listProjects(
            @RequestParam(value = "keyword", defaultValue = "") String keyword,
            @RequestParam(value = "sortField", defaultValue = "id") String sortField,
            @RequestParam(value = "sortDir", defaultValue = "asc") String sortDir,
            Model model) {

        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortField).ascending() : Sort.by(sortField).descending();

        List<Project> projects;
        if (keyword != null && !keyword.isEmpty()) {
            projects = projectRepository.findByProjectNameContainingIgnoreCaseOrClientContainingIgnoreCase(keyword, keyword, sort);
        } else {
            projects = projectRepository.findAll(sort);
        }

        model.addAttribute("projects", projects);
        model.addAttribute("keyword", keyword);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");

        return "list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("project", new Project());
        return "form";
    }

    @PostMapping("/create")
    public String createProject(@Valid @ModelAttribute("project") Project project, BindingResult bindingResult) {
        validateDate(project, bindingResult);
        if (bindingResult.hasErrors()) {
            return "form";
        }
        projectRepository.save(project);
        return "redirect:/projects";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Project project = projectRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid project Id:" + id));
        model.addAttribute("project", project);
        return "form";
    }

    @PostMapping("/edit/{id}")
    public String updateProject(@PathVariable("id") Long id, @Valid @ModelAttribute("project") Project project, BindingResult bindingResult) {
        validateDate(project, bindingResult);
        if (bindingResult.hasErrors()) {
            return "form";
        }
        project.setId(id);
        projectRepository.save(project);
        return "redirect:/projects";
    }

    @GetMapping("/delete/{id}")
    public String deleteProject(@PathVariable("id") Long id) {
        Project project = projectRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid project Id:" + id));
        projectRepository.delete(project);
        return "redirect:/projects";
    }

    private void validateDate(Project project, BindingResult bindingResult) {
        if (project.getStartDate() != null && project.getEndDate() != null) {
            if (project.getEndDate().isBefore(project.getStartDate())) {
                bindingResult.rejectValue("endDate", "error.project", "Ngày kết thúc phải lớn hơn hoặc bằng ngày bắt đầu");
            }
        }
    }
}