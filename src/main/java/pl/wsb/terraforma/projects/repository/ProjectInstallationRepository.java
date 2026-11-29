package pl.wsb.terraforma.projects.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.terraforma.projects.entity.ProjectInstallation;

import java.util.List;

public interface ProjectInstallationRepository extends JpaRepository<ProjectInstallation, Long> {

    // P3: zużycie energii na projekt, od największego
    @Query("""
            select p.name as projectName,
                   count(pi) as installations,
                   sum(pi.energyUsedKwh) as energyKwh
            from ProjectInstallation pi join pi.project p
            group by p.id, p.name
            order by sum(pi.energyUsedKwh) desc
            """)
    List<ProjectEnergy> energyPerProject();
}