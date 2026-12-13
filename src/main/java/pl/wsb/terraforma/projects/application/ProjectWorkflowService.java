package pl.wsb.terraforma.projects.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.terraforma.projects.dto.ProjectResponse;
import pl.wsb.terraforma.projects.entity.Project;
import pl.wsb.terraforma.projects.entity.ProjectStatus;
import pl.wsb.terraforma.projects.repository.ProjectRepository;

import java.time.LocalDate;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Serwis cyklu życia projektu (warstwa application): wyszukiwanie po statusie i zmiana statusu.
 * Cykl życia: PROPOSED → APPROVED → IN_PROGRESS → COMPLETED, wyjścia: REJECTED (z PROPOSED) i ABORTED (z APPROVED albo IN_PROGRESS).
 */
@Service
@Transactional(readOnly = true)
public class ProjectWorkflowService {

    private static final Map<ProjectStatus, Set<ProjectStatus>> ALLOWED = Map.of(
            ProjectStatus.PROPOSED, EnumSet.of(ProjectStatus.APPROVED, ProjectStatus.REJECTED),
            ProjectStatus.APPROVED, EnumSet.of(ProjectStatus.IN_PROGRESS, ProjectStatus.ABORTED),
            ProjectStatus.IN_PROGRESS, EnumSet.of(ProjectStatus.COMPLETED, ProjectStatus.ABORTED),
            ProjectStatus.COMPLETED, EnumSet.noneOf(ProjectStatus.class),
            ProjectStatus.REJECTED, EnumSet.noneOf(ProjectStatus.class),
            ProjectStatus.ABORTED, EnumSet.noneOf(ProjectStatus.class));

    private final ProjectRepository projects;

    public ProjectWorkflowService(ProjectRepository projects) {
        this.projects = projects;
    }

    public List<ProjectResponse> byStatus(ProjectStatus status) {
        return projects.findByStatusOrderByDeadlineAsc(status).stream().map(ProjectResponse::from).toList();
    }

    // reguły biznesowe: tylko przejścia zgodne z cyklem życia (409), zatwierdzić można projekt z terminem w przyszłości
    // i z wartością docelową różną od wyjściowej (409); brak projektu: 404
    @Transactional
    public ProjectResponse changeStatus(Long id, ProjectStatus newStatus) {
        Project project = projects.findById(id).orElseThrow(() -> new ResourceNotFoundException("Projekt", id));
        ProjectStatus current = project.getStatus();
        if (!ALLOWED.get(current).contains(newStatus)) {
            throw new ProjectRuleViolationException("Zmiana statusu " + current + " → " + newStatus + " jest niedozwolona");
        }
        if (newStatus == ProjectStatus.APPROVED) {
            if (project.getDeadline() == null || !project.getDeadline().isAfter(LocalDate.now())) {
                throw new ProjectRuleViolationException("Projekt można zatwierdzić tylko z terminem w przyszłości");
            }
            if (project.getTarget().getTargetValue().compareTo(project.getTarget().getBaselineValue()) == 0) {
                throw new ProjectRuleViolationException("Wartość docelowa musi różnić się od wartości wyjściowej");
            }
        }
        project.changeStatus(newStatus);
        return ProjectResponse.from(project);
    }
}
