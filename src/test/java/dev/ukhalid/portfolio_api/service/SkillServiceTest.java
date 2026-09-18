package dev.ukhalid.portfolio_api.service;

import dev.ukhalid.portfolio_api.model.Skill;
import dev.ukhalid.portfolio_api.repository.SkillRepository;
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
public class SkillServiceTest {
    @Mock
    private SkillRepository skillRepository;

    private SkillService skillService;

    @BeforeEach
    void setup() {
        skillService = new SkillService(skillRepository);
    }

    @Test
    void getSkills_ShouldReturnAllSkills() {
        Skill skill = new Skill();

        skill.setId(1);
        skill.setName("JavaScript");
        skill.setStartDate(LocalDate.of(2025, 10, 24));

        List<Skill> skills = List.of(skill);

        when(this.skillRepository.findAll()).thenReturn(skills);

        Iterable<Skill> retrievedSkills = this.skillService.getSkills();

        assertEquals(skills, retrievedSkills);
        verify(skillRepository).findAll();
    }

    @Test
    void createSkill_ShouldReturnCreatedSkill() {
        Skill skill = new Skill();

        skill.setId(1);
        skill.setName("JavaScript");
        skill.setStartDate(LocalDate.of(2025, 10, 24));

        when(this.skillRepository.save(skill)).thenReturn(skill);

        Skill result = this.skillService.createSkill(skill);

        assertEquals(skill, result);
        verify(skillRepository).save(skill);
    }

    @Test
    void updateSkill_shouldReturnUpdatedSkill() {
        Skill existingSkill = new Skill();

        existingSkill.setId(1);
        existingSkill.setName("Old Skill Name");
        existingSkill.setStartDate(LocalDate.of(2025, 10, 24));

        Skill updatedSkill = new Skill();

        updatedSkill.setName("Java");
        updatedSkill.setStartDate(LocalDate.of(2026, 10, 24));

        when(skillRepository.findById(1)).thenReturn(Optional.of(existingSkill));
        when(skillRepository.save(existingSkill)).thenReturn(existingSkill);

        Skill result = this.skillService.updateSkill(1, updatedSkill);

        assertEquals(existingSkill.getId(), result.getId());
        assertEquals(updatedSkill.getName(), result.getName());
        assertEquals(updatedSkill.getStartDate(), result.getStartDate());
        verify(skillRepository).findById(1);
        verify(skillRepository).save(existingSkill);

    }

    @Test
    void updateSkill_shouldReturnNullIfSkillDoesNotExist() {

        Skill updatedSkill = new Skill();

        updatedSkill.setName("Java");
        updatedSkill.setStartDate(LocalDate.of(2026, 10, 24));

        when(this.skillRepository.findById(999)).thenReturn(Optional.empty());

        Skill result = this.skillService.updateSkill(999, updatedSkill);

        assertNull(result);
        verify(skillRepository).findById(999);
    }

    @Test
    void deleteSkill_ShouldReturnDeletedSkill() {
        Skill skill = new Skill();

        skill.setId(1);
        skill.setName("JavaScript");
        skill.setStartDate(LocalDate.of(2025, 10, 24));

        when(this.skillRepository.findById(1)).thenReturn(Optional.of(skill));

        Skill result = this.skillService.deleteSkill(1);

        assertEquals(skill, result);
        verify(this.skillRepository).findById(1);
        verify(this.skillRepository).delete(skill);
    }

    @Test
    void deleteSkill_shouldReturnNullWhenSkillDoesNotExist() {
        when(this.skillRepository.findById(1)).thenReturn(Optional.empty());

        Skill result = this.skillService.deleteSkill(1);

        assertNull(result);
        verify(this.skillRepository).findById(1);
    }
}
