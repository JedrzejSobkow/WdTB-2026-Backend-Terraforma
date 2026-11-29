package pl.wsb.terraforma.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.terraforma.infrastructure.entity.MaintenanceTicket;

public interface MaintenanceTicketRepository extends JpaRepository<MaintenanceTicket, Long> {
}