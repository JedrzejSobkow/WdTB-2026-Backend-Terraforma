package pl.wsb.terraforma.projects.web;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// baza w pamięci: test nie dotyka pliku ./data/wdtb, z którego korzysta uruchomiona aplikacja
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:lab05;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE")
@AutoConfigureMockMvc
class ProjectDetailsControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @DisplayName("GET /api/projects/1 zwraca projekt z data.sql")
    void byIdReturnsProject() throws Exception {
        mvc.perform(get("/api/projects/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.zoneName").value("Dolina Marinera"))
                .andExpect(jsonPath("$.targetParameter").value("PRESSURE_PA"));
    }

    @Test
    @DisplayName("GET /api/projects/9999 daje 404 w formacie ProblemDetail")
    void byIdUnknownIs404() throws Exception {
        mvc.perform(get("/api/projects/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Nie znaleziono"))
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    @DisplayName("GET /api/projects/energy-report zwraca zestawienie GROUP BY (P3)")
    void energyReportReturnsRows() throws Exception {
        mvc.perform(get("/api/projects/energy-report"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(2))))
                .andExpect(jsonPath("$[0].projectName").exists())
                .andExpect(jsonPath("$[0].installations").value(2));
    }
}
