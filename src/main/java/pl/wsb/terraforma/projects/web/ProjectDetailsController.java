package pl.wsb.terraforma.projects.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.terraforma.projects.application.ProjectDetailsService;
import pl.wsb.terraforma.projects.dto.ProjectEnergyResponse;
import pl.wsb.terraforma.projects.dto.ProjectResponse;

import java.util.List;

/** Kontroler REST: jeden projekt i raport zużycia energii (warstwa web). Woła tylko serwis, zwraca tylko DTO. */
@RestController
@RequestMapping("/api/projects")
public class ProjectDetailsController {

    private final ProjectDetailsService service;

    public ProjectDetailsController(ProjectDetailsService service) {
        this.service = service;
    }

    // GET /api/projects/7 → 200 albo 404 (ResourceNotFoundException obsługuje ApiErrors)
    @GetMapping("/{id}")
    public ProjectResponse byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // GET /api/projects/energy-report → raport z pytania inwestora P3 (zużycie energii na projekt)
    @GetMapping("/energy-report")
    public List<ProjectEnergyResponse> energyReport() {
        return service.energyReport();
    }
}
