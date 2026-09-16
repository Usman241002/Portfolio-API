package dev.ukhalid.portfolio_api.repository;

import dev.ukhalid.portfolio_api.model.Skill;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class SkillRepositoryTest {

    @Autowired
    private SkillRepository skillRepository;

    Skill seedSkill() {
        Skill skill = new Skill();

        skill.setName("JavaScript");
        skill.setStartDate(LocalDate.of(2025, 10, 24));

        return this.skillRepository.save(skill);
    }

    List<Skill> seedMultipleSkills() {
        Skill skill1 = new Skill();
        Skill skill2 = new Skill();
        Skill skill3 = new Skill();

        skill1.setName("JavaScript");
        skill1.setStartDate(LocalDate.of(2025, 10, 24));

        skill2.setName("Flutter");
        skill2.setStartDate(LocalDate.of(2024, 1, 10));

        skill3.setName("HTML");
        skill3.setStartDate(LocalDate.of(2023, 7, 3));

        return List.of(this.skillRepository.save(skill1), this.skillRepository.save(skill2), this.skillRepository.save(skill3));
    }

    @Test
    void shouldReturnEmptyWhenSkillDoesNotExist() {
        // Arrange
        int nonExistentId = 999;

        // Act
        Optional<Skill> retrievedSkill = this.skillRepository.findById(nonExistentId);

        // Assert
        assertTrue(retrievedSkill.isEmpty());
    }

    @Test
    void shouldRetrieveAllSkills() {
        //Arrange
        List<Skill> skills = this.seedMultipleSkills();

        //Act
        Iterable<Skill> retrievedSkills = this.skillRepository.findAll();
        int count = 0;

        for (Skill skill : retrievedSkills) {
            count++;
        }

        //Assert
        assertEquals(skills.size(), count);
    }

    @Test
    void shouldCreateSkill() {
        Skill skill = new Skill();

        skill.setName("Javascript");
        skill.setStartDate(LocalDate.of(2002, 10, 24));

        this.skillRepository.save(skill);

        Optional<Skill> retrievedSkillOptional = this.skillRepository.findById(skill.getId());

        assertTrue(retrievedSkillOptional.isPresent());

        Skill retrievedSkill = retrievedSkillOptional.get();

        assertEquals(skill.getId(), retrievedSkill.getId());
        assertEquals(skill.getName(), retrievedSkill.getName());
        assertEquals(skill.getStartDate(), retrievedSkill.getStartDate());
    }

    @Test
    void shouldUpdateSkill() {
        Skill skill = this.seedSkill();

        skill.setName("Flutter");
        this.skillRepository.save(skill);

        Optional<Skill> retrievedSkillOptional = this.skillRepository.findById(skill.getId());
        assertTrue(retrievedSkillOptional.isPresent());

        Skill retrievedSkill = retrievedSkillOptional.get();

        assertEquals(skill.getId(), retrievedSkill.getId());
        assertEquals("Flutter", retrievedSkill.getName());

    }

    @Test
    void shouldDeleteSkill() {
        //Arrange
        Skill skill = this.seedSkill();

        //Act
        this.skillRepository.delete(skill);

        Optional<Skill> retrievedSkillOptional = this.skillRepository.findById(skill.getId());

        //Assert
        assertTrue(retrievedSkillOptional.isEmpty());
    }
}
