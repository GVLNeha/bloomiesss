package com.indhu.myfirstapp;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

// Small automatic checks of the server's rules. Run them with: mvn test
@SpringBootTest
@AutoConfigureMockMvc
class NameApiTest {

    private static final String APP_ADDRESS = "https://bloomiesss.lovable.app";

    @Autowired
    private MockMvc mockMvc;

    @Test
    void storesTheNameAndReturnsIt() throws Exception {
        mockMvc.perform(post("/api/name")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"name\": \"Indhu\" }"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/name"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Indhu"));
    }

    @Test
    void refusesAnEmptyName() throws Exception {
        mockMvc.perform(post("/api/name")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"name\": \"   \" }"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void refusesBrokenJson() throws Exception {
        mockMvc.perform(post("/api/name")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("this is not json"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void healthAnswersOk() throws Exception {
        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ok"));
    }

    @Test
    void allowsThePublishedApp() throws Exception {
        mockMvc.perform(get("/api/name").header("Origin", APP_ADDRESS))
                .andExpect(header().string("Access-Control-Allow-Origin", APP_ADDRESS));
    }

    @Test
    void refusesOtherWebsites() throws Exception {
        mockMvc.perform(get("/api/name").header("Origin", "https://some-other-site.example.com"))
                .andExpect(status().isForbidden());
    }
}
