package pl.wsb.terraforma.projects.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.terraforma.account.domain.UserAccount;
import pl.wsb.terraforma.account.repository.UserAccountRepository;
import pl.wsb.terraforma.projects.dto.NewProjectRequest;
import pl.wsb.terraforma.projects.dto.ProjectResponse;
import pl.wsb.terraforma.projects.entity.Project;
import pl.wsb.terraforma.projects.entity.ProjectStatus;
import pl.wsb.terraforma.projects.entity.ProjectTarget;
import pl.wsb.terraforma.projects.repository.ProjectRepository;
import pl.wsb.terraforma.territory.entity.Zone;
import pl.wsb.terraforma.territory.repository.ZoneRepository;

import java.util.List;

/**
 * Serwis projektów (warstwa application): przypadki użycia projektów.
 * Kontroler woła tylko serwis, serwis woła repozytoria i mapuje encje na DTO.
 */
@Service
@Transactional(readOnly = true)
public class ProjectService {

    private final ProjectRepository projects;
    private final ZoneRepository zones;
    private final UserAccountRepository accounts;

    public ProjectService(ProjectRepository projects, ZoneRepository zones, UserAccountRepository accounts) {
        this.projects = projects;
        this.zones = zones;
        this.accounts = accounts;
    }

    public List<ProjectResponse> all() {
        return projects.findAll().stream().map(ProjectResponse::from).toList();
    }

    // reguły biznesowe: strefa i kierownik muszą istnieć (404), wartość docelowa musi różnić się od wyjściowej (409);
    // nowy projekt zawsze startuje w statusie PROPOSED
    @Transactional
    public ProjectResponse create(NewProjectRequest request) {
        Zone zone = zones.findById(request.getZoneId())
                .orElseThrow(() -> new ResourceNotFoundException("Strefa", request.getZoneId()));
        UserAccount manager = accounts.findById(request.getManagerId())
                .orElseThrow(() -> new ResourceNotFoundException("Konto", request.getManagerId()));
        if (request.getTargetValue().compareTo(request.getBaselineValue()) == 0) {
            throw new ProjectRuleViolationException("Wartość docelowa musi różnić się od wartości wyjściowej");
        }
        ProjectTarget target = new ProjectTarget(request.getTargetParameter(), request.getBaselineValue(), request.getTargetValue());
        Project saved = projects.save(new Project(zone, manager, request.getName(), target,
                request.getEnergyBudgetKwh(), request.getDeadline(), ProjectStatus.PROPOSED));
        return ProjectResponse.from(saved);
    }
}
