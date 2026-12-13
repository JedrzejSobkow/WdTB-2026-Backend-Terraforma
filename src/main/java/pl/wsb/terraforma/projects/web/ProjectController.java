package pl.wsb.terraforma.projects.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.terraforma.projects.application.ProjectService;
import pl.wsb.terraforma.projects.dto.NewProjectRequest;
import pl.wsb.terraforma.projects.dto.ProjectResponse;

import java.net.URI;
import java.util.List;

/** Kontroler REST projektów (warstwa web): HTTP ↔ DTO. Nie zna repozytoriów ani encji. */
@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    // GET /api/projects → 200 i lista
    @GetMapping
    public List<ProjectResponse> all() {
        return service.all();
    }

    // POST /api/projects → 201 Created z nagłówkiem Location; 400 przy błędach walidacji, 404 gdy brak strefy/konta, 409 przy złamanej regule
    @PostMapping
    public ResponseEntity<ProjectResponse> create(@Valid @RequestBody NewProjectRequest request) {
        ProjectResponse saved = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
}
