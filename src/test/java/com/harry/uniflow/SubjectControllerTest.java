package com.harry.uniflow;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

public class SubjectControllerTest {
    private final MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new SubjectController(new SubjectRepository())).setControllerAdvice(new GlobalExceptionHandler())
            .build();
            
    @Test
    void create_Return201() throws Exception {
        mockMvc.perform(post("/subjects").contentType(MediaType.APPLICATION_JSON).content("""
                {"code":"COMP2021","name":"test"}
                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("COMP2021"))
                .andExpect(jsonPath("$.name").value("test"));

    }

    @Test
    void handleDuplicate() throws Exception {
        mockMvc.perform(post("/subjects").contentType(MediaType.APPLICATION_JSON).content("""
                {"code":"COMP2021","name":"test"}
                """));
        mockMvc.perform(post("/subjects").contentType(MediaType.APPLICATION_JSON).content("""
                {"code":"comp2021","name":"test"}
                """))
                .andExpect(status().isConflict())
                .andExpect(content().string("Subject already exists: COMP2021"));
    }

    @Test
    void getAll_nothingSaved_returnsEmptyList() throws Exception {
        mockMvc.perform(get("/subjects"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void getByCode_ignoresCase() throws Exception {
        mockMvc.perform(post("/subjects").contentType(MediaType.APPLICATION_JSON).content("""
                {"code":"COMP2021","name":"test"}
                """));

        mockMvc.perform(get("/subjects/comp2021"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("COMP2021"));
    }

    @Test
    void getByCode_notSaved_returns404() throws Exception {
        mockMvc.perform(get("/subjects/COMP9999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string(""));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "{\"code\":\"\",\"name\":\"DSA\"}",
            "{\"code\":\"   \",\"name\":\"DSA\"}",
            "{\"name\":\"DSA\"}"
    })
    void create_noCode_returns400(String json) throws Exception {
        mockMvc.perform(post("/subjects").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("Code is required"))
                .andExpect(jsonPath("$.name").doesNotExist());
    }

    @Test
    void create_blankName_returns400() throws Exception {
        mockMvc.perform(post("/subjects").contentType(MediaType.APPLICATION_JSON).content("""
                {"code":"COMP2021","name":""}
                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").value("Name is required"))
                .andExpect(jsonPath("$.code").doesNotExist());
    }

    @Test
    void create_bothBlank_reportsBothAndSavesNothing() throws Exception {
        mockMvc.perform(post("/subjects").contentType(MediaType.APPLICATION_JSON).content("""
                {"code":"","name":""}
                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("Code is required"))
                .andExpect(jsonPath("$.name").value("Name is required"));

        mockMvc.perform(get("/subjects"))
                .andExpect(jsonPath("$.length()").value(0));
    }

    private void saveComp2021() throws Exception {
        mockMvc.perform(post("/subjects").contentType(MediaType.APPLICATION_JSON).content("""
                {"code":"COMP2021","name":"DSA"}
                """))
                .andExpect(status().isCreated());
    }

    @Test
    void delete_existing_returns204AndRemovesIt() throws Exception {
        saveComp2021();

        mockMvc.perform(delete("/subjects/comp2021")).andExpect(status().isNoContent());
        mockMvc.perform(get("/subjects/COMP2021")).andExpect(status().isNotFound());
    }

    @Test
    void delete_neverSaved_returns404() throws Exception {
        mockMvc.perform(delete("/subjects/COMP9999")).andExpect(status().isNotFound());
    }

    @Test
    void delete_twice_secondReturns404() throws Exception {
        saveComp2021();

        mockMvc.perform(delete("/subjects/COMP2021")).andExpect(status().isNoContent());
        mockMvc.perform(delete("/subjects/COMP2021")).andExpect(status().isNotFound());
    }

    @Test
    void delete_thenSaveAgain_returns201() throws Exception {
        saveComp2021();
        mockMvc.perform(delete("/subjects/COMP2021")).andExpect(status().isNoContent());

        saveComp2021(); // 201 again: the code is free after the delete
    }

    @Test
    void update_existing_returns200AndSavesNewName() throws Exception {
        saveComp2021();

        mockMvc.perform(put("/subjects/COMP2021").contentType(MediaType.APPLICATION_JSON).content("""
                {"name":"Web Dev"}
                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("COMP2021"))
                .andExpect(jsonPath("$.name").value("Web Dev"));

        mockMvc.perform(get("/subjects/COMP2021"))
                .andExpect(jsonPath("$.name").value("Web Dev"));
    }

    @Test
    void update_unknownCode_returns404AndCreatesNothing() throws Exception {
        mockMvc.perform(put("/subjects/COMP9999").contentType(MediaType.APPLICATION_JSON).content("""
                {"name":"Web Dev"}
                """))
                .andExpect(status().isNotFound());

        mockMvc.perform(get("/subjects/COMP9999")).andExpect(status().isNotFound());
    }

    @Test
    void update_blankName_returns400AndKeepsOldName() throws Exception {
        saveComp2021();

        mockMvc.perform(put("/subjects/COMP2021").contentType(MediaType.APPLICATION_JSON).content("""
                {"name":""}
                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").value("Subject's name is required"));

        mockMvc.perform(get("/subjects/COMP2021"))
                .andExpect(jsonPath("$.name").value("DSA"));
    }

    @Test
    void update_lowercaseCode_returns200WithUppercaseCode() throws Exception {
        saveComp2021();

        mockMvc.perform(put("/subjects/comp2021").contentType(MediaType.APPLICATION_JSON).content("""
                {"name":"Web Dev"}
                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("COMP2021"));
    }

    @Test
    void create_lowercaseCode_returnsAndStoresUppercase() throws Exception {
        mockMvc.perform(post("/subjects").contentType(MediaType.APPLICATION_JSON).content("""
                {"code":"comp2021","name":"DSA"}
                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("COMP2021"));

        mockMvc.perform(get("/subjects/comp2021"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("COMP2021"));
    }
}
