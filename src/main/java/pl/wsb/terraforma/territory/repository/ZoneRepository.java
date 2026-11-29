package pl.wsb.terraforma.territory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.terraforma.territory.entity.Zone;

public interface ZoneRepository extends JpaRepository<Zone, Long> {
}