package pl.wsb.terraforma.projects.dto;

import jakarta.validation.constraints.NotNull;
import pl.wsb.terraforma.projects.entity.ProjectStatus;

/** DTO żądania PATCH /api/projects/{id}/status: nowy status projektu. */
public class ChangeStatusRequest {

    @NotNull
    private ProjectStatus status;

    public ProjectStatus getStatus() { return status; }
    public void setStatus(ProjectStatus status) { this.status = status; }
}
