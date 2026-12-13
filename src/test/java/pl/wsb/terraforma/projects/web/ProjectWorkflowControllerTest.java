package pl.wsb.terraforma.projects.web;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// baza w pamięci: test nie dotyka pliku ./data/wdtb, z którego korzysta uruchomiona aplikacja
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:lab05;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE")
@AutoConfigureMockMvc
class ProjectWorkflowControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @DisplayName("GET /api/projects/search?status=ABORTED zwraca tylko projekty przerwane")
    void searchByStatus() throws Exception {
        mvc.perform(get("/api/projects/search").param("status", "ABORTED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[*].status", everyItem(is("ABORTED"))));
    }

    @Test
    @DisplayName("GET /api/projects/search z nieznanym statusem daje 400")
    void searchUnknownStatus() throws Exception {
        mvc.perform(get("/api/projects/search").param("status", "NIE_MA_TAKIEGO"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("PATCH /api/projects/3/status: z ABORTED nie ma powrotu, 409")
    void abortedCannotBeReopened() throws Exception {
        mvc.perform(patch("/api/projects/3/status").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"status\":\"IN_PROGRESS\"}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.title").value("Naruszona reguła biznesowa"));
    }

    @Test
    @DisplayName("PATCH /api/projects/2/status: PROPOSED → APPROVED działa (200)")
    void proposedCanBeApproved() throws Exception {
        mvc.perform(patch("/api/projects/2/status").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"status\":\"APPROVED\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("APPROVED"));
    }

    @Test
    @DisplayName("PATCH /api/projects/9999/status daje 404")
    void unknownProject() throws Exception {
        mvc.perform(patch("/api/projects/9999/status").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"status\":\"APPROVED\"}"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("PATCH /api/projects/1/status bez statusu w treści daje 400")
    void missingStatus() throws Exception {
        mvc.perform(patch("/api/projects/1/status").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
    }
}
