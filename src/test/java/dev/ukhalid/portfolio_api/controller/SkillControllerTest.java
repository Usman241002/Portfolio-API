package dev.ukhalid.portfolio_api.controller;

import dev.ukhalid.portfolio_api.model.Skill;
import dev.ukhalid.portfolio_api.service.JwtService;
import dev.ukhalid.portfolio_api.service.SkillService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SkillController.class)
public class SkillControllerTest {
    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private SkillService skillService;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnSkills() throws Exception {
        Skill skill = new Skill();
        skill.setId(1);
        skill.setName("Java");
        skill.setStartDate(LocalDate.of(2002, 10, 24));

        when(skillService.getSkills()).thenReturn(List.of(skill));

        mockMvc.perform(get("/skills"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Java"))
                .andExpect(jsonPath("$[0].startDate").value("2002-10-24"));
    }

    @Test
    void shouldReturnSkillUponCreatingSkill() throws Exception {
        Skill skill = new Skill();
        skill.setId(1);
        skill.setName("Java");
        skill.setStartDate(LocalDate.of(2002, 10, 24));

        when(skillService.createSkill(any(Skill.class))).thenReturn(skill);

        mockMvc.perform(
                        post("/skills")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                        {
                                            "name": "Java",
                                            "startDate": "2002-10-24"
                                        }
                                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Java"))
                .andExpect(jsonPath("$.startDate").value("2002-10-24"));
    }
}
