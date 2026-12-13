package pl.wsb.terraforma.projects.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.terraforma.projects.application.ProjectService;

/** Kontroler REST projektów (warstwa web): HTTP ↔ DTO. Nie zna repozytoriów ani encji. */
@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }
}
