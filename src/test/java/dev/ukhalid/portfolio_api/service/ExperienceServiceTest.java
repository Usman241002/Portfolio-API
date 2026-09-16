package dev.ukhalid.portfolio_api.service;

import dev.ukhalid.portfolio_api.model.Experience;
import dev.ukhalid.portfolio_api.repository.ExperienceRepository;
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
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ExperienceServiceTest {
    @Mock
    private ExperienceRepository experienceRepository;

    private ExperienceService experienceService;

    @BeforeEach
    void setUp() {
        experienceService = new ExperienceService(experienceRepository);
    }

    @Test
    void getAllExperience_ShouldReturnALlExperience() {
        // Arrange
        Experience experience = new Experience();

        List<Experience> experienceList = List.of(experience);

        //Act
        when(experienceRepository.findAll()).thenReturn(experienceList);

        Iterable<Experience> result = experienceService.getAllExperiences();

        // Assert
        assertEquals(experienceList, result);
        verify(experienceRepository).findAll();
    }

    @Test
    void createExperience_ShouldReturnCreatedExperience() {
        // Arrange
        Experience experience = new Experience();

        experience.setTitle("BSc (Hons) Software Engineering");
        experience.setCompany("Coventry University");
        experience.setLocation("Coventry, UK");
        experience.setStartDate(LocalDate.of(2022, 9, 1));
        experience.setEndDate(LocalDate.of(2026, 6, 30));
        experience.setDescription("Software engineering degree");

        when(experienceRepository.save(experience)).thenReturn(experience);

        // Act

        Experience createdExperience = experienceService.createExperience(experience);

        // Assert

        assertEquals(experience, createdExperience);
        verify(experienceRepository).save(experience);
    }

    @Test
    void updateExperience_ShouldReturnNullIfExperienceDoesNotExist() {
        Experience experience = new Experience();

        experience.setTitle("BSc (Hons) Software Engineering");

        when(experienceRepository.findById(1)).thenReturn(Optional.empty());

        Experience updatedExperience = experienceService.updateExperience(1, experience);

        assertNull(updatedExperience);
    }

    @Test
    void updateExperience_ShouldReturnUpdatedExperience() {

        // Arrange

        Experience existingExperience = new Experience();

        existingExperience.setTitle("Old Title");
        existingExperience.setCompany("Old University");
        existingExperience.setLocation("Old Location");
        existingExperience.setStartDate(LocalDate.of(2020, 9, 1));
        existingExperience.setEndDate(LocalDate.of(2024, 6, 30));
        existingExperience.setDescription("Old description");


        Experience updatedExperience = new Experience();

        updatedExperience.setTitle("BSc Software Engineering");
        updatedExperience.setCompany("Coventry University");
        updatedExperience.setLocation("Coventry, UK");
        updatedExperience.setStartDate(LocalDate.of(2022, 9, 1));
        updatedExperience.setEndDate(LocalDate.of(2026, 6, 30));
        updatedExperience.setDescription("Software engineering degree");


        when(experienceRepository.findById(1))
                .thenReturn(Optional.of(existingExperience));

        when(experienceRepository.save(existingExperience))
                .thenReturn(existingExperience);


        // Act
        Experience result =
                experienceService.updateExperience(1, updatedExperience);


        // Assert
        assertEquals("BSc Software Engineering", result.getTitle());
        assertEquals("Coventry University", result.getCompany());
        assertEquals("Coventry, UK", result.getLocation());
        assertEquals(LocalDate.of(2022, 9, 1), result.getStartDate());
        assertEquals(LocalDate.of(2026, 6, 30), result.getEndDate());
        assertEquals("Software engineering degree", result.getDescription());

        verify(experienceRepository).findById(1);
        verify(experienceRepository).save(existingExperience);
    }

    @Test
    void deleteExperience_ShouldReturnNullIfExperienceDoesNotExist() {
        when(experienceRepository.findById(1)).thenReturn(Optional.empty());

        Experience deletedExperience = experienceService.deleteExperience(1);

        assertNull(deletedExperience);
    }

    @Test
    void deleteExperience_ShouldReturnDeletedExperience() {
        Experience existingExperience = new Experience();

        existingExperience.setTitle("Old Title");
        existingExperience.setCompany("Old University");
        existingExperience.setLocation("Old Location");
        existingExperience.setStartDate(LocalDate.of(2020, 9, 1));
        existingExperience.setEndDate(LocalDate.of(2024, 6, 30));
        existingExperience.setDescription("Old description");

        when(experienceRepository.findById(1)).thenReturn(Optional.of(existingExperience));

        Experience deletedExperience = experienceService.deleteExperience(1);

        assertEquals(existingExperience, deletedExperience);
        verify(experienceRepository).delete(existingExperience);
    }
}
