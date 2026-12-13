package pl.wsb.terraforma.projects.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import pl.wsb.terraforma.projects.entity.TargetParameter;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO żądania POST /api/projects z warunkami Bean Validation: @Valid w kontrolerze zwraca 400,
 * zanim kod serwisu się wykona. Jackson tworzy obiekt konstruktorem bez argumentów i wypełnia pola setterami.
 */
public class NewProjectRequest {

    @NotNull
    private Long zoneId;
    @NotNull
    private Long managerId;
    @NotBlank
    @Size(max = 150)
    private String name;
    @NotNull
    private TargetParameter targetParameter;
    @NotNull
    private BigDecimal baselineValue;
    @NotNull
    private BigDecimal targetValue;
    @NotNull
    @Positive
    private BigDecimal energyBudgetKwh;
    @NotNull
    @Future
    private LocalDate deadline;

    public Long getZoneId() { return zoneId; }
    public void setZoneId(Long zoneId) { this.zoneId = zoneId; }
    public Long getManagerId() { return managerId; }
    public void setManagerId(Long managerId) { this.managerId = managerId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public TargetParameter getTargetParameter() { return targetParameter; }
    public void setTargetParameter(TargetParameter targetParameter) { this.targetParameter = targetParameter; }
    public BigDecimal getBaselineValue() { return baselineValue; }
    public void setBaselineValue(BigDecimal baselineValue) { this.baselineValue = baselineValue; }
    public BigDecimal getTargetValue() { return targetValue; }
    public void setTargetValue(BigDecimal targetValue) { this.targetValue = targetValue; }
    public BigDecimal getEnergyBudgetKwh() { return energyBudgetKwh; }
    public void setEnergyBudgetKwh(BigDecimal energyBudgetKwh) { this.energyBudgetKwh = energyBudgetKwh; }
    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
}
