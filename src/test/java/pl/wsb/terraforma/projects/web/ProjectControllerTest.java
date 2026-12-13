package pl.wsb.terraforma.projects.web;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// baza w pamięci: test nie dotyka pliku ./data/wdtb, z którego korzysta uruchomiona aplikacja
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:lab05;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE")
@AutoConfigureMockMvc
class ProjectControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @DisplayName("GET /api/projects zwraca listę projektów z data.sql")
    void listReturnsProjects() throws Exception {
        mvc.perform(get("/api/projects"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(3))))
                .andExpect(jsonPath("$[0].zoneName").exists())
                .andExpect(jsonPath("$[0].managerName").exists());
    }

    @Test
    @DisplayName("POST /api/projects: poprawne dane dają 201 i Location")
    void createReturns201() throws Exception {
        mvc.perform(post("/api/projects").contentType(MediaType.APPLICATION_JSON).content("""
                        {"zoneId":1,"managerId":1,"name":"Test: więcej CO2 w Dolinie Marinera",
                         "targetParameter":"CO2_PERCENT","baselineValue":95,"targetValue":96,
                         "energyBudgetKwh":1000.00,"deadline":"2999-01-01"}"""))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", containsString("/api/projects/")))
                .andExpect(jsonPath("$.status").value("PROPOSED"))
                .andExpect(jsonPath("$.zoneName").value("Dolina Marinera"));
    }

    @Test
    @DisplayName("POST /api/projects: puste imię i termin w przeszłości dają 400")
    void createValidationFails() throws Exception {
        mvc.perform(post("/api/projects").contentType(MediaType.APPLICATION_JSON).content("""
                        {"zoneId":1,"managerId":1,"name":"",
                         "targetParameter":"CO2_PERCENT","baselineValue":95,"targetValue":96,
                         "energyBudgetKwh":1000.00,"deadline":"2000-01-01"}"""))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/projects: wartość docelowa równa wyjściowej daje 409")
    void createRuleViolation() throws Exception {
        mvc.perform(post("/api/projects").contentType(MediaType.APPLICATION_JSON).content("""
                        {"zoneId":1,"managerId":1,"name":"Bez zmiany",
                         "targetParameter":"CO2_PERCENT","baselineValue":95,"targetValue":95,
                         "energyBudgetKwh":1000.00,"deadline":"2999-01-01"}"""))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.title").value("Naruszona reguła biznesowa"));
    }

    @Test
    @DisplayName("POST /api/projects: nieistniejąca strefa daje 404")
    void createUnknownZone() throws Exception {
        mvc.perform(post("/api/projects").contentType(MediaType.APPLICATION_JSON).content("""
                        {"zoneId":9999,"managerId":1,"name":"Nigdzie",
                         "targetParameter":"CO2_PERCENT","baselineValue":95,"targetValue":96,
                         "energyBudgetKwh":1000.00,"deadline":"2999-01-01"}"""))
                .andExpect(status().isNotFound());
    }
}
