package pl.wsb.terraforma.projects.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.terraforma.projects.entity.Project;
import pl.wsb.terraforma.projects.entity.ProjectStatus;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByZone_Name(String zoneName);

    // projekty w podanym statusie, od najbliższego terminu
    List<Project> findByStatusOrderByDeadlineAsc(ProjectStatus status);
}
