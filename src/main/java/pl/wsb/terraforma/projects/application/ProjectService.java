package pl.wsb.terraforma.projects.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.terraforma.projects.repository.ProjectRepository;

/**
 * Serwis projektów (warstwa application): przypadki użycia projektów.
 * Kontroler woła tylko serwis, serwis woła repozytoria i mapuje encje na DTO.
 */
@Service
@Transactional(readOnly = true)
public class ProjectService {

    private final ProjectRepository projects;

    public ProjectService(ProjectRepository projects) {
        this.projects = projects;
    }
}
