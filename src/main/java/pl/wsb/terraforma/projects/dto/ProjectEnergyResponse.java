package pl.wsb.terraforma.projects.dto;

import pl.wsb.terraforma.projects.repository.ProjectEnergy;

import java.math.BigDecimal;

/** DTO wiersza raportu „zużycie energii przez projekty” (pytanie P3 z LAB 04). */
public class ProjectEnergyResponse {

    private final String projectName;
    private final long installations;
    private final BigDecimal energyKwh;

    public ProjectEnergyResponse(String projectName, long installations, BigDecimal energyKwh) {
        this.projectName = projectName;
        this.installations = installations;
        this.energyKwh = energyKwh;
    }

    public static ProjectEnergyResponse from(ProjectEnergy row) {
        return new ProjectEnergyResponse(row.getProjectName(), row.getInstallations(), row.getEnergyKwh());
    }

    public String getProjectName() { return projectName; }
    public long getInstallations() { return installations; }
    public BigDecimal getEnergyKwh() { return energyKwh; }
}
