package pl.wsb.terraforma.projects.web;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.terraforma.projects.application.ProjectWorkflowService;
import pl.wsb.terraforma.projects.dto.ChangeStatusRequest;
import pl.wsb.terraforma.projects.dto.ProjectResponse;
import pl.wsb.terraforma.projects.entity.ProjectStatus;

import java.util.List;

/** Kontroler REST: wyszukiwanie projektów po statusie i zmiana statusu (warstwa web). Woła tylko serwis, zwraca tylko DTO. */
@RestController
@RequestMapping("/api/projects")
public class ProjectWorkflowController {

    private final ProjectWorkflowService service;

    public ProjectWorkflowController(ProjectWorkflowService service) {
        this.service = service;
    }

    // GET /api/projects/search?status=IN_PROGRESS → 200 i lista (400, gdy status nie istnieje)
    @GetMapping("/search")
    public List<ProjectResponse> search(@RequestParam ProjectStatus status) {
        return service.byStatus(status);
    }

    // PATCH /api/projects/1/status z {"status":"COMPLETED"} → 200 i projekt; 404 brak projektu, 409 niedozwolona zmiana
    @PatchMapping("/{id}/status")
    public ProjectResponse changeStatus(@PathVariable Long id, @Valid @RequestBody ChangeStatusRequest request) {
        return service.changeStatus(id, request.getStatus());
    }
}
