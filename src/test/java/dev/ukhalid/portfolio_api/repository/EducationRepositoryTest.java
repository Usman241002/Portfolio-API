package dev.ukhalid.portfolio_api.repository;

import dev.ukhalid.portfolio_api.model.Education;
import dev.ukhalid.portfolio_api.model.Skill;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class EducationRepositoryTest {

    @Autowired
    private EducationRepository educationRepository;

    Education seedEducation() {
        Education education = new Education();

        education.setTitle("BSc (Hons) Software Engineering");
        education.setInstitution("Coventry University");
        education.setLocation("Coventry, UK");
        education.setStartDate(LocalDate.of(2022, 9, 1));
        education.setEndDate(LocalDate.of(2026, 6, 30));
        education.setGrade("First Class Honours");
        education.setDescription("Software engineering degree");

        return educationRepository.save(education);
    }

    List<Education> seedMultipleEducation() {
        Education degree = new Education();
        degree.setTitle("BSc (Hons) Software Engineering");
        degree.setInstitution("Coventry University");
        degree.setLocation("Coventry, UK");
        degree.setStartDate(LocalDate.of(2022, 9, 1));
        degree.setEndDate(LocalDate.of(2026, 6, 30));
        degree.setGrade("First Class Honours");
        degree.setDescription("Software engineering degree");

        Education college = new Education();
        college.setTitle("A Levels");
        college.setInstitution("Birmingham College");
        college.setLocation("Birmingham, UK");
        college.setStartDate(LocalDate.of(2020, 9, 1));
        college.setEndDate(LocalDate.of(2022, 6, 30));
        college.setGrade("AAA");
        college.setDescription("A Level studies");

        return List.of(
                educationRepository.save(degree),
                educationRepository.save(college)
        );
    }

    @Test
    void shouldReturnEmptyWhenEducationDoesNotExist() {
        // Arrange
        int nonExistentId = 999;

        // Act
        Optional<Education> retrievedEducation = this.educationRepository.findById(nonExistentId);

        // Assert
        assertTrue(retrievedEducation.isEmpty());
    }

    @Test
    void shouldRetrieveEducation() {
        Education savedEducation = this.seedEducation();

        Optional<Education> retrievedEducationOptional = educationRepository.findById(savedEducation.getId());

        assertTrue(retrievedEducationOptional.isPresent());

        Education retrievedEducation = retrievedEducationOptional.get();

        assertEquals(savedEducation.getTitle(), retrievedEducation.getTitle());
        assertEquals(savedEducation.getInstitution(), retrievedEducation.getInstitution());
        assertEquals(savedEducation.getStartDate(), retrievedEducation.getStartDate());
    }

    @Test
    void shouldRetrieveAllEducation() {
        List<Education> educations = this.seedMultipleEducation();

        Iterable<Education> retrievedAllEducation = educationRepository.findAll();

        int count = 0;

        for (Education education : retrievedAllEducation) {
            count++;
        }

        assertEquals(educations.size(), count);
    }

    @Test
    void shouldSaveEducation() {
        //Arrange
        Education education = new Education();

        education.setTitle("BSc (Hons) Software Engineering");
        education.setInstitution("Coventry University");
        education.setLocation("Coventry, UK");
        education.setStartDate(LocalDate.of(2022, 9, 1));
        education.setEndDate(LocalDate.of(2026, 6, 30));
        education.setGrade("First Class");
        education.setDescription("Software engineering degree");

        //Act
        Education savedEducation = educationRepository.save(education);

        //Assert
        assertNotNull(savedEducation.getId());
    }

    @Test
    void shouldUpdateEducation() {
        Education education = this.seedEducation();

        Optional<Education> educationToUpdateOptional = this.educationRepository.findById(education.getId());
        Education educationToUpdate = educationToUpdateOptional.get();

        educationToUpdate.setTitle("Updated Title");

        Education updatedEducation = this.educationRepository.save(educationToUpdate);

        assertEquals("Updated Title", updatedEducation.getTitle());
    }

    @Test
    void shouldDeleteEducation() {
        Education educationToDelete = this.seedEducation();

        this.educationRepository.delete(educationToDelete);

        Optional<Education> deletedEducationOptional = this.educationRepository.findById(educationToDelete.getId());

        assertTrue(deletedEducationOptional.isEmpty());
    }

}
