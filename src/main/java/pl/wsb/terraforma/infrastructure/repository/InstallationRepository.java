package pl.wsb.terraforma.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.terraforma.infrastructure.entity.Installation;
import pl.wsb.terraforma.territory.entity.ZoneStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface InstallationRepository extends JpaRepository<Installation, Long> {

    // P1: instalacje w strefach o podanym statusie, od najdawniej uruchomionej
    List<Installation> findByZone_StatusOrderByCommissionedAtAsc(ZoneStatus status);

    // P2: instalacje z co najmniej jednym zgłoszeniem w okresie, każda raz
    @Query("""
            select distinct i
            from MaintenanceTicket t join t.installation i
            where t.openedAt between :from and :to
            """)
    List<Installation> withTicketsOpenedBetween(@Param("from") LocalDateTime from,
                                                @Param("to") LocalDateTime to);
}