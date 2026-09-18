package dev.ukhalid.portfolio_api.service;

import dev.ukhalid.portfolio_api.model.Project;
import dev.ukhalid.portfolio_api.repository.ProjectRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    private ProjectService projectService;

    @BeforeEach
    void setup() {
        projectService = new ProjectService(projectRepository);
    }

    @Test
    void getProjects_ShouldReturnAllProjects() {

        Project project = new Project();

        project.setId(1);
        project.setSlug("portfolio");
        project.setTitle("Portfolio");
        project.setSubtitle("My developer portfolio");

        List<Project> projects = List.of(project);

        when(projectRepository.findAll()).thenReturn(projects);

        Iterable<Project> result = projectService.getProjects();

        assertEquals(projects, result);
        verify(projectRepository).findAll();
    }

    @Test
    void createProject_ShouldReturnCreatedProject() {

        Project project = new Project();

        project.setId(1);
        project.setSlug("portfolio");
        project.setTitle("Portfolio");
        project.setSubtitle("My developer portfolio");

        when(projectRepository.save(project)).thenReturn(project);

        Project result = projectService.createProject(project);

        assertEquals(project, result);
        verify(projectRepository).save(project);
    }

    @Test
    void getProjectById_ShouldReturnProjectWhenProjectExists() {

        Project project = new Project();

        project.setId(1);
        project.setSlug("portfolio");
        project.setTitle("Portfolio");

        when(projectRepository.findById(1)).thenReturn(Optional.of(project));

        Project result = projectService.getProjectById(1);

        assertEquals(project, result);
        verify(projectRepository).findById(1);
    }

    @Test
    void getProjectById_ShouldReturnNullWhenProjectDoesNotExist() {

        when(projectRepository.findById(999)).thenReturn(Optional.empty());

        Project result = projectService.getProjectById(999);

        assertNull(result);
        verify(projectRepository).findById(999);
    }

    @Test
    void updateProject_ShouldReturnUpdatedProject() {

        Project existingProject = new Project();

        existingProject.setId(1);
        existingProject.setSlug("old-project");
        existingProject.setTitle("Old Title");
        existingProject.setSubtitle("Old Subtitle");
        existingProject.setClient("Old Client");
        existingProject.setRole("Old Role");
        existingProject.setStartDate(LocalDate.of(2025, 1, 1));
        existingProject.setEndDate(LocalDate.of(2025, 6, 1));
        existingProject.setDescription("Old description");
        existingProject.setRepositoryUrl("https://github.com/old");
        existingProject.setDemoUrl("https://old.example.com");
        existingProject.setIsFeatured(false);
        existingProject.setIsKodonProject(false);

        Project updatedProject = new Project();

        updatedProject.setSlug("new-project");
        updatedProject.setTitle("New Title");
        updatedProject.setSubtitle("New Subtitle");
        updatedProject.setClient("New Client");
        updatedProject.setRole("Software Engineer");
        updatedProject.setStartDate(LocalDate.of(2026, 1, 1));
        updatedProject.setEndDate(LocalDate.of(2026, 6, 1));
        updatedProject.setDescription("New description");
        updatedProject.setRepositoryUrl("https://github.com/new");
        updatedProject.setDemoUrl("https://new.example.com");
        updatedProject.setIsFeatured(true);
        updatedProject.setIsKodonProject(true);

        when(projectRepository.findById(1)).thenReturn(Optional.of(existingProject));
        when(projectRepository.save(existingProject)).thenReturn(existingProject);

        Project result = projectService.updateProject(1, updatedProject);

        assertEquals(updatedProject.getSlug(), result.getSlug());
        assertEquals(updatedProject.getTitle(), result.getTitle());
        assertEquals(updatedProject.getSubtitle(), result.getSubtitle());
        assertEquals(updatedProject.getClient(), result.getClient());
        assertEquals(updatedProject.getRole(), result.getRole());
        assertEquals(updatedProject.getStartDate(), result.getStartDate());
        assertEquals(updatedProject.getEndDate(), result.getEndDate());
        assertEquals(updatedProject.getDescription(), result.getDescription());
        assertEquals(updatedProject.getRepositoryUrl(), result.getRepositoryUrl());
        assertEquals(updatedProject.getDemoUrl(), result.getDemoUrl());
        assertEquals(updatedProject.getIsFeatured(), result.getIsFeatured());
        assertEquals(updatedProject.getIsKodonProject(), result.getIsKodonProject());

        assertEquals(1, result.getId());

        verify(projectRepository).findById(1);
        verify(projectRepository).save(existingProject);
    }

    @Test
    void updateProject_ShouldReturnNullWhenProjectDoesNotExist() {

        Project updatedProject = new Project();

        updatedProject.setTitle("New Project");

        when(projectRepository.findById(999)).thenReturn(Optional.empty());

        Project result = projectService.updateProject(999, updatedProject);

        assertNull(result);

        verify(projectRepository).findById(999);
        verify(projectRepository, never()).save(any());
    }

    @Test
    void deleteProject_ShouldReturnDeletedProject() {

        Project project = new Project();

        project.setId(1);
        project.setSlug("portfolio");
        project.setTitle("Portfolio");

        when(projectRepository.findById(1)).thenReturn(Optional.of(project));

        Project result = projectService.deleteProject(1);

        assertEquals(project, result);

        verify(projectRepository).findById(1);
        verify(projectRepository).delete(project);
    }

    @Test
    void deleteProject_ShouldReturnNullWhenProjectDoesNotExist() {

        when(projectRepository.findById(999)).thenReturn(Optional.empty());

        Project result = projectService.deleteProject(999);

        assertNull(result);

        verify(projectRepository).findById(999);
        verify(projectRepository, never()).delete(any());
    }

    @Test
    void getFeaturedProjects_ShouldReturnFeaturedProjects() {

        Project project = new Project();

        project.setId(1);
        project.setTitle("Featured Project");
        project.setIsFeatured(true);

        List<Project> projects = List.of(project);

        when(projectRepository.findByIsFeatured(true)).thenReturn(projects);

        Iterable<Project> result = projectService.getFeaturedProjects();

        assertEquals(projects, result);

        verify(projectRepository).findByIsFeatured(true);
    }

    @Test
    void getKodonProjects_ShouldReturnKodonProjects() {

        Project project = new Project();

        project.setId(1);
        project.setTitle("Kodon Project");
        project.setIsKodonProject(true);

        List<Project> projects = List.of(project);

        when(projectRepository.findByIsKodonProject(true)).thenReturn(projects);

        Iterable<Project> result = projectService.getKodonProjects();

        assertEquals(projects, result);

        verify(projectRepository).findByIsKodonProject(true);
    }
}
