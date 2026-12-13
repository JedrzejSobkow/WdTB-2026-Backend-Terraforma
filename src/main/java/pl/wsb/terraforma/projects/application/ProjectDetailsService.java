package pl.wsb.terraforma.projects.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.terraforma.projects.dto.ProjectEnergyResponse;
import pl.wsb.terraforma.projects.dto.ProjectResponse;
import pl.wsb.terraforma.projects.repository.ProjectInstallationRepository;
import pl.wsb.terraforma.projects.repository.ProjectRepository;

import java.util.List;

/**
 * Serwis szczegółów i raportów projektów (warstwa application): jeden projekt po id oraz raport z pytania P3.
 * Zależności przez konstruktor; encje nie wychodzą poza serwis, do kontrolera trafiają tylko DTO.
 */
@Service
@Transactional(readOnly = true)
public class ProjectDetailsService {

    private final ProjectRepository projects;
    private final ProjectInstallationRepository allocations;

    public ProjectDetailsService(ProjectRepository projects, ProjectInstallationRepository allocations) {
        this.projects = projects;
        this.allocations = allocations;
    }

    // brak projektu: ResourceNotFoundException (404, obsługa w ApiErrors)
    public ProjectResponse byId(Long id) {
        return projects.findById(id)
                .map(ProjectResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Projekt", id));
    }

    // pytanie inwestora P3 z LAB 04 wystawione jako raport: zużycie energii na projekt, od największego
    public List<ProjectEnergyResponse> energyReport() {
        return allocations.energyPerProject().stream().map(ProjectEnergyResponse::from).toList();
    }
}
