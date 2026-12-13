package pl.wsb.terraforma.projects.dto;

import pl.wsb.terraforma.projects.entity.Project;
import pl.wsb.terraforma.projects.entity.ProjectStatus;
import pl.wsb.terraforma.projects.entity.TargetParameter;

import java.math.BigDecimal;
import java.time.LocalDate;

/** DTO odpowiedzi: projekt w API. Encja nie wychodzi poza serwis; mapowanie robi metoda from(). */
public class ProjectResponse {

    private final Long id;
    private final String name;
    private final String zoneName;
    private final String managerName;
    private final TargetParameter targetParameter;
    private final BigDecimal baselineValue;
    private final BigDecimal targetValue;
    private final BigDecimal energyBudgetKwh;
    private final LocalDate deadline;
    private final ProjectStatus status;

    public ProjectResponse(Long id, String name, String zoneName, String managerName, TargetParameter targetParameter,
                           BigDecimal baselineValue, BigDecimal targetValue, BigDecimal energyBudgetKwh,
                           LocalDate deadline, ProjectStatus status) {
        this.id = id;
        this.name = name;
        this.zoneName = zoneName;
        this.managerName = managerName;
        this.targetParameter = targetParameter;
        this.baselineValue = baselineValue;
        this.targetValue = targetValue;
        this.energyBudgetKwh = energyBudgetKwh;
        this.deadline = deadline;
        this.status = status;
    }

    /** Wywoływać w transakcji serwisu: czyta powiązania LAZY (strefa, kierownik). */
    public static ProjectResponse from(Project p) {
        return new ProjectResponse(p.getId(), p.getName(), p.getZone().getName(), p.getManager().getDisplayName(),
                p.getTarget().getTargetParameter(), p.getTarget().getBaselineValue(), p.getTarget().getTargetValue(),
                p.getEnergyBudgetKwh(), p.getDeadline(), p.getStatus());
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getZoneName() { return zoneName; }
    public String getManagerName() { return managerName; }
    public TargetParameter getTargetParameter() { return targetParameter; }
    public BigDecimal getBaselineValue() { return baselineValue; }
    public BigDecimal getTargetValue() { return targetValue; }
    public BigDecimal getEnergyBudgetKwh() { return energyBudgetKwh; }
    public LocalDate getDeadline() { return deadline; }
    public ProjectStatus getStatus() { return status; }
}
