package dev.ukhalid.portfolio_api.service;

import dev.ukhalid.portfolio_api.model.Education;
import dev.ukhalid.portfolio_api.repository.EducationRepository;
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
public class EducationServiceTest {
    @Mock
    private EducationRepository educationRepository;

    private EducationService educationService;

    @BeforeEach
    void setUp() {
        educationService = new EducationService(educationRepository);
    }

    @Test
    void getAllEducation_ShouldReturnALlEducation() {
        // Arrange
        Education education = new Education();

        List<Education> educationList = List.of(education);

        //Act
        when(educationRepository.findAll()).thenReturn(educationList);

        Iterable<Education> result = educationService.getAllEducation();

        // Assert
        assertEquals(educationList, result);
        verify(educationRepository).findAll();
    }

    @Test
    void createEducation_ShouldReturnCreatedEducation() {
        // Arrange
        Education education = new Education();

        education.setTitle("BSc (Hons) Software Engineering");
        education.setInstitution("Coventry University");
        education.setLocation("Coventry, UK");
        education.setStartDate(LocalDate.of(2022, 9, 1));
        education.setEndDate(LocalDate.of(2026, 6, 30));
        education.setGrade("First Class");
        education.setDescription("Software engineering degree");

        when(educationRepository.save(education)).thenReturn(education);

        // Act

        Education createdEducation = educationService.createEducation(education);

        // Assert

        assertEquals(education, createdEducation);
        verify(educationRepository).save(education);
    }

    @Test
    void updateEducation_ShouldReturnNullIfEducationDoesNotExist() {
        Education education = new Education();

        education.setTitle("BSc (Hons) Software Engineering");

        when(educationRepository.findById(1)).thenReturn(Optional.empty());

        Education updatedEducation = educationService.updateEducation(1, education);

        assertNull(updatedEducation);
    }

    @Test
    void updateEducation_ShouldReturnUpdatedEducation() {

        // Arrange

        Education existingEducation = new Education();

        existingEducation.setTitle("Old Title");
        existingEducation.setInstitution("Old University");
        existingEducation.setLocation("Old Location");
        existingEducation.setStartDate(LocalDate.of(2020, 9, 1));
        existingEducation.setEndDate(LocalDate.of(2024, 6, 30));
        existingEducation.setGrade("2:1");
        existingEducation.setDescription("Old description");


        Education updatedEducation = new Education();

        updatedEducation.setTitle("BSc Software Engineering");
        updatedEducation.setInstitution("Coventry University");
        updatedEducation.setLocation("Coventry, UK");
        updatedEducation.setStartDate(LocalDate.of(2022, 9, 1));
        updatedEducation.setEndDate(LocalDate.of(2026, 6, 30));
        updatedEducation.setGrade("First Class");
        updatedEducation.setDescription("Software engineering degree");


        when(educationRepository.findById(1))
                .thenReturn(Optional.of(existingEducation));

        when(educationRepository.save(existingEducation))
                .thenReturn(existingEducation);


        // Act
        Education result =
                educationService.updateEducation(1, updatedEducation);


        // Assert
        assertEquals("BSc Software Engineering", result.getTitle());
        assertEquals("Coventry University", result.getInstitution());
        assertEquals("Coventry, UK", result.getLocation());
        assertEquals(LocalDate.of(2022, 9, 1), result.getStartDate());
        assertEquals(LocalDate.of(2026, 6, 30), result.getEndDate());
        assertEquals("First Class", result.getGrade());
        assertEquals("Software engineering degree", result.getDescription());

        verify(educationRepository).findById(1);
        verify(educationRepository).save(existingEducation);
    }

    @Test
    void deleteEducation_ShouldReturnNullIfEducationDoesNotExist() {
        when(educationRepository.findById(1)).thenReturn(Optional.empty());

        Education deletedEducation = educationService.deleteEducation(1);

        assertNull(deletedEducation);
    }

    @Test
    void deleteEducation_ShouldReturnDeletedEducation() {
        Education existingEducation = new Education();

        existingEducation.setTitle("Old Title");
        existingEducation.setInstitution("Old University");
        existingEducation.setLocation("Old Location");
        existingEducation.setStartDate(LocalDate.of(2020, 9, 1));
        existingEducation.setEndDate(LocalDate.of(2024, 6, 30));
        existingEducation.setGrade("2:1");
        existingEducation.setDescription("Old description");

        when(educationRepository.findById(1)).thenReturn(Optional.of(existingEducation));

        Education deletedEducation = educationService.deleteEducation(1);

        assertEquals(existingEducation, deletedEducation);
        verify(educationRepository).delete(existingEducation);
    }
}
