package com.harry.uniflow;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;


public class SubjectControllerTest {
    private final MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new SubjectController(new SubjectRepository()))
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
    void handleDuplicate() throws Exception{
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
}
