package com.harry.uniflow;

import static org.hamcrest.Matchers.nullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class AssessmentControllerTest {

    private final SubjectRepository subjectRepository = new SubjectRepository();
    private final MockMvc mockMvc = MockMvcBuilders
            .standaloneSetup(new AssessmentController(subjectRepository, new AssessmentRepository()))
            .setControllerAdvice(new GlobalExceptionHandler())
            .build();

    @BeforeEach
    void saveSubject() {
        subjectRepository.save(new Subject("COMP2021", "DSA"));
    }

    private ResultActions postAssessment(String code, String json) throws Exception {
        return mockMvc.perform(post("/subjects/" + code + "/assessments")
                .contentType(MediaType.APPLICATION_JSON).content(json));
    }

    @Test
    void findAll_noneAdded_returnsEmptyList() throws Exception {
        mockMvc.perform(get("/subjects/COMP2021/assessments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void findAll_unknownSubject_returns404() throws Exception {
        mockMvc.perform(get("/subjects/COMP9999/assessments"))
                .andExpect(status().isNotFound());
    }

    @Test
    void create_marked_returns201WithWeightedScore() throws Exception {
        postAssessment("COMP2021", """
                {"title":"Quiz","weightPercent":20,"mark":80}
                """)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Quiz"))
                .andExpect(jsonPath("$.weightedScore").value(16.0));
    }

    @Test
    void create_unmarked_returns201WithNullWeightedScore() throws Exception {
        postAssessment("COMP2021", """
                {"title":"Exam","weightPercent":50}
                """)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.weightedScore").value(nullValue()));
    }

    @Test
    void create_unknownSubject_returns404() throws Exception {
        postAssessment("COMP9999", """
                {"title":"Quiz","weightPercent":20}
                """)
                .andExpect(status().isNotFound());
    }

    @Test
    void create_invalidFields_reportsBothAndSavesNothing() throws Exception {
        postAssessment("COMP2021", """
                {"title":"","weightPercent":150}
                """)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Title is required"))
                .andExpect(jsonPath("$.weightPercent").value("Weight must be 0-100"));

        mockMvc.perform(get("/subjects/COMP2021/assessments"))
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void create_noWeight_returns400() throws Exception {
        postAssessment("COMP2021", """
                {"title":"Quiz"}
                """)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.weightPercent").value("Weight is required"));
    }

    @Test
    void create_lowercaseCode_isFoundByUppercase() throws Exception {
        postAssessment("comp2021", """
                {"title":"Quiz","weightPercent":20}
                """)
                .andExpect(status().isCreated());

        mockMvc.perform(get("/subjects/COMP2021/assessments"))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Quiz"));
    }
}