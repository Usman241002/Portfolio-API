package dev.ukhalid.portfolio_api.repository;

import dev.ukhalid.portfolio_api.model.Experience;
import dev.ukhalid.portfolio_api.model.enums.EmploymentType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class ExperienceRepositoryTest {

    @Autowired
    private ExperienceRepository experienceRepository;

    Experience seedExperience() {
        Experience experience = new Experience();

        experience.setTitle("Software Engineer");
        experience.setCompany("KODON");
        experience.setEmploymentType(EmploymentType.FULL_TIME);
        experience.setLocation("Birmingham, UK");
        experience.setStartDate(LocalDate.of(2026, 8, 1));
        experience.setEndDate(null);
        experience.setDescription("Software engineering and digital solutions development.");

        return this.experienceRepository.save(experience);
    }

    List<Experience> seedMultipleExperiences() {
        Experience softwareEngineer = new Experience();

        softwareEngineer.setTitle("Software Engineer");
        softwareEngineer.setCompany("KODON");
        softwareEngineer.setEmploymentType(EmploymentType.FULL_TIME);
        softwareEngineer.setLocation("Birmingham, UK");
        softwareEngineer.setStartDate(LocalDate.of(2026, 8, 1));
        softwareEngineer.setEndDate(null);
        softwareEngineer.setDescription("Software engineering and digital solutions development.");


        Experience freelanceDeveloper = new Experience();

        freelanceDeveloper.setTitle("Freelance Software Developer");
        freelanceDeveloper.setCompany("Self-Employed");
        freelanceDeveloper.setEmploymentType(EmploymentType.FREELANCE);
        freelanceDeveloper.setLocation("Birmingham, UK");
        freelanceDeveloper.setStartDate(LocalDate.of(2024, 1, 1));
        freelanceDeveloper.setEndDate(null);
        freelanceDeveloper.setDescription("Developing websites and software solutions for small businesses.");

        return List.of(
                experienceRepository.save(softwareEngineer),
                experienceRepository.save(freelanceDeveloper)
        );
    }

    @Test
    void shouldReturnEmptyWhenExperienceDoesNotExist() {
        // Arrange
        int nonExistentId = 999;

        // Act
        Optional<Experience> retrievedExperience = this.experienceRepository.findById(nonExistentId);

        // Assert
        assertTrue(retrievedExperience.isEmpty());
    }

    @Test
    void shouldRetrieveExperience() {
        Experience savedExperience = this.seedExperience();

        Optional<Experience> retrievedExperienceOptional = experienceRepository.findById(savedExperience.getId());

        assertTrue(retrievedExperienceOptional.isPresent());

        Experience retrievedExperience = retrievedExperienceOptional.get();

        assertEquals(savedExperience.getTitle(), retrievedExperience.getTitle());
        assertEquals(savedExperience.getCompany(), retrievedExperience.getCompany());
        assertEquals(savedExperience.getStartDate(), retrievedExperience.getStartDate());
    }

    @Test
    void shouldRetrieveAllExperiences() {
        List<Experience> experiences = this.seedMultipleExperiences();

        Iterable<Experience> retrievedAllExperience = experienceRepository.findAll();

        int count = 0;

        for (Experience experience : retrievedAllExperience) {
            count++;
        }

        assertEquals(experiences.size(), count);
    }

    @Test
    void shouldSaveExperience() {
        //Arrange
        Experience experience = new Experience();

        experience.setTitle("BSc (Hons) Software Engineering");
        experience.setCompany("Coventry University");
        experience.setLocation("Coventry, UK");
        experience.setStartDate(LocalDate.of(2022, 9, 1));
        experience.setEndDate(LocalDate.of(2026, 6, 30));
        experience.setDescription("Software engineering degree");

        //Act
        Experience savedExperience = experienceRepository.save(experience);

        //Assert
        assertNotNull(savedExperience.getId());
    }

    @Test
    void shouldUpdateExperience() {
        Experience experience = this.seedExperience();

        Optional<Experience> experienceToUpdateOptional = this.experienceRepository.findById(experience.getId());
        Experience experienceToUpdate = experienceToUpdateOptional.get();

        experienceToUpdate.setTitle("Updated Title");

        Experience updatedExperience = this.experienceRepository.save(experienceToUpdate);

        assertEquals("Updated Title", updatedExperience.getTitle());
    }

    @Test
    void shouldDeleteExperience() {
        Experience experienceToDelete = this.seedExperience();

        this.experienceRepository.delete(experienceToDelete);

        Optional<Experience> deletedExperienceOptional = this.experienceRepository.findById(experienceToDelete.getId());

        assertTrue(deletedExperienceOptional.isEmpty());
    }

}
