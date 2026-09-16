package dev.ukhalid.portfolio_api.repository;

import dev.ukhalid.portfolio_api.model.Project;
import dev.ukhalid.portfolio_api.model.ProjectSection;
import dev.ukhalid.portfolio_api.model.enums.ImagePosition;
import dev.ukhalid.portfolio_api.model.enums.ProjectStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
public class ProjectRepositoryTest {
    @Autowired
    private ProjectRepository projectRepository;

    Project seedProject() {
        Project project = new Project();

        project.setSlug("taskflow");
        project.setTitle("TaskFlow");
        project.setSubtitle("Collaborative project management platform");
        project.setClient("TaskFlow Ltd");
        project.setRole("Full-Stack Developer");

        project.setStartDate(LocalDate.of(2025, 3, 1));
        project.setEndDate(LocalDate.of(2025, 6, 30));

        project.setDescription("A web-based project management platform designed to help small teams " + "organise tasks, track progress, and collaborate effectively.");

        project.setStatus(ProjectStatus.COMPLETED);

        project.setRepositoryUrl("https://github.com/example/taskflow");
        project.setDemoUrl("https://taskflow.example.com");
        project.setThumbnailUrl("https://example.com/images/taskflow-thumbnail.png");

        project.setIsFeatured(true);
        project.setIsKodonProject(false);

        ProjectSection section1 = new ProjectSection();
        section1.setDisplayIndex(0);
        section1.setImageUrl("dashboard.png");
        section1.setImagePosition(ImagePosition.RIGHT);
        section1.setContent("The dashboard allows users to view projects, monitor deadlines, " + "and see recently updated tasks.");

        ProjectSection section2 = new ProjectSection();
        section2.setDisplayIndex(1);
        section2.setImageUrl("tasks.png");
        section2.setImagePosition(ImagePosition.LEFT);
        section2.setContent("Users can create tasks, assign them to team members, set priorities, " + "and track their progress.");

        ProjectSection section3 = new ProjectSection();
        section3.setDisplayIndex(2);
        section3.setImageUrl(null);
        section3.setImagePosition(ImagePosition.NONE);
        section3.setContent("The application was designed with maintainability, responsive design, " + "and separation of frontend and backend concerns in mind.");

        project.setSections(List.of(section1, section2, section3));

        return projectRepository.save(project);
    }

    List<Project> seedMultipleProjects() {

        Project project1 = new Project();

        project1.setSlug("taskflow");
        project1.setTitle("TaskFlow");
        project1.setSubtitle("Collaborative project management platform");
        project1.setClient("TaskFlow Ltd");
        project1.setRole("Full-Stack Developer");
        project1.setStartDate(LocalDate.of(2025, 3, 1));
        project1.setEndDate(LocalDate.of(2025, 6, 30));
        project1.setDescription("A collaborative project management platform for small teams.");
        project1.setStatus(ProjectStatus.COMPLETED);
        project1.setRepositoryUrl("https://github.com/example/taskflow");
        project1.setDemoUrl("https://taskflow.example.com");
        project1.setThumbnailUrl("taskflow.png");
        project1.setIsFeatured(true);
        project1.setIsKodonProject(false);


        Project project2 = new Project();

        project2.setSlug("greenleaf-gardens");
        project2.setTitle("GreenLeaf Gardens");
        project2.setSubtitle("Business website for a landscaping company");
        project2.setClient("GreenLeaf Gardens");
        project2.setRole("Full-Stack Developer");
        project2.setStartDate(LocalDate.of(2025, 7, 1));
        project2.setEndDate(LocalDate.of(2025, 8, 15));
        project2.setDescription("A responsive business website allowing customers to view services " + "and submit enquiries.");
        project2.setStatus(ProjectStatus.COMPLETED);
        project2.setRepositoryUrl("https://github.com/example/greenleaf-gardens");
        project2.setDemoUrl("https://greenleaf.example.com");
        project2.setThumbnailUrl("greenleaf.png");
        project2.setIsFeatured(false);
        project2.setIsKodonProject(true);


        Project project3 = new Project();

        project3.setSlug("inventory-manager");
        project3.setTitle("Inventory Manager");
        project3.setSubtitle("Stock management system for small businesses");
        project3.setClient("Stockwise Ltd");
        project3.setRole("Backend Developer");
        project3.setStartDate(LocalDate.of(2026, 1, 15));
        project3.setEndDate(null);
        project3.setDescription("An inventory management system for tracking products, stock levels, " + "and inventory changes.");
        project3.setStatus(ProjectStatus.ONGOING);
        project3.setRepositoryUrl("https://github.com/example/inventory-manager");
        project3.setDemoUrl(null);
        project3.setThumbnailUrl("inventory-manager.png");
        project3.setIsFeatured(true);
        project3.setIsKodonProject(false);


        Project project4 = new Project();

        project4.setSlug("community-hub");
        project4.setTitle("Community Hub");
        project4.setSubtitle("Online platform for local community organisations");
        project4.setClient("Community Hub");
        project4.setRole("Software Developer");
        project4.setStartDate(LocalDate.of(2024, 9, 1));
        project4.setEndDate(LocalDate.of(2025, 1, 31));
        project4.setDescription("A platform for local organisations to publish announcements, " + "events, and useful community information.");
        project4.setStatus(ProjectStatus.ARCHIVED);
        project4.setRepositoryUrl(null);
        project4.setDemoUrl("https://community.example.com");
        project4.setThumbnailUrl(null);
        project4.setIsFeatured(false);
        project4.setIsKodonProject(true);


        return List.of(this.projectRepository.save(project1), this.projectRepository.save(project2), this.projectRepository.save(project3), this.projectRepository.save(project4));
    }

    @Test
    void shouldReturnEmptyWhenProjectDoesNotExist() {
        // Arrange
        int nonExistentId = 999;

        // Act
        Optional<Project> retrievedProject = this.projectRepository.findById(nonExistentId);

        // Assert
        assertTrue(retrievedProject.isEmpty());
    }

    @Test
    void shouldRetrieveProject() {
        Project project = this.seedProject();

        Optional<Project> retrievedProjectOptional = this.projectRepository.findById(project.getId());

        assertTrue(retrievedProjectOptional.isPresent());

        Project retrievedProject = retrievedProjectOptional.get();

        assertEquals(project.getId(), retrievedProject.getId());
        assertEquals(project.getSlug(), retrievedProject.getSlug());
        assertEquals(project.getTitle(), retrievedProject.getTitle());
        assertEquals(project.getSubtitle(), retrievedProject.getSubtitle());
        assertEquals(project.getClient(), retrievedProject.getClient());
        assertEquals(project.getRole(), retrievedProject.getRole());
        assertEquals(project.getStartDate(), retrievedProject.getStartDate());
        assertEquals(project.getEndDate(), retrievedProject.getEndDate());
        assertEquals(project.getDescription(), retrievedProject.getDescription());
        assertEquals(project.getStatus(), retrievedProject.getStatus());
        assertEquals(project.getRepositoryUrl(), retrievedProject.getRepositoryUrl());
        assertEquals(project.getDemoUrl(), retrievedProject.getDemoUrl());
        assertEquals(project.getThumbnailUrl(), retrievedProject.getThumbnailUrl());
        assertEquals(project.getIsFeatured(), retrievedProject.getIsFeatured());
        assertEquals(project.getIsKodonProject(), retrievedProject.getIsKodonProject());
        assertEquals(project.getSections(), retrievedProject.getSections());
    }

    @Test
    void shouldRetrieveAllProjects() {
        List<Project> projects = this.seedMultipleProjects();

        Iterable<Project> retrievedAllProjects = this.projectRepository.findAll();

        int count = 0;

        for (Project project : retrievedAllProjects) {
            count++;
        }

        assertEquals(projects.size(), count);
    }

    @Test
    void shouldRetrieveOnlyIsFeaturedProjects() {
        List<Project> projects = this.seedMultipleProjects();

        Iterable<Project> retrievedAllFeaturedProjects = this.projectRepository.findByIsFeatured(true);

        for (Project project : retrievedAllFeaturedProjects) {
            assertTrue(project.getIsFeatured());
        }
    }

    @Test
    void shouldRetrieveOnlyIsKodonProjects() {
        List<Project> projects = this.seedMultipleProjects();

        Iterable<Project> retrievedAllKodonProjects = this.projectRepository.findByIsKodonProject(true);

        for (Project project : retrievedAllKodonProjects) {
            assertTrue(project.getIsKodonProject());
        }
    }

    @Test
    void shouldReturnNoFeaturedProjectsWhenNoneExist() {
        Iterable<Project> retrievedAllFeaturedProjects = this.projectRepository.findByIsFeatured(true);


        int count = 0;
        for (Project project : retrievedAllFeaturedProjects) {
            count++;
        }

        assertEquals(0, count);
    }

    @Test
    void shouldReturnNoKodonProjectsWhenNoneExist() {
        Iterable<Project> retrievedAllKodonProjects = this.projectRepository.findByIsKodonProject(true);


        int count = 0;
        for (Project project : retrievedAllKodonProjects) {
            count++;
        }

        assertEquals(0, count);
    }

    @Test
    void shouldUpdateProject() {
        Project project = this.seedProject();

        project.setTitle("Test Title");

        this.projectRepository.save(project);

        Optional<Project> retrievedProjectOptional = this.projectRepository.findById(project.getId());
        assertTrue(retrievedProjectOptional.isPresent());

        Project retrievedProject = retrievedProjectOptional.get();

        assertEquals("Test Title", retrievedProject.getTitle());
    }

    @Test
    void shouldDeleteProject() {
        Project projectToDelete = this.seedProject();

        this.projectRepository.delete(projectToDelete);

        Optional<Project> deletedProjectOptional = this.projectRepository.findById(projectToDelete.getId());

        assertTrue(deletedProjectOptional.isEmpty());
    }
}
