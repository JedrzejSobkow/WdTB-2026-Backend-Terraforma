package pl.wsb.terraforma.projects.repository;

import java.math.BigDecimal;

public interface ProjectEnergy {
    String getProjectName();
    long getInstallations();
    BigDecimal getEnergyKwh();
}