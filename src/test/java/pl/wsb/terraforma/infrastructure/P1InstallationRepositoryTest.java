package pl.wsb.terraforma.infrastructure;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.terraforma.infrastructure.entity.Installation;
import pl.wsb.terraforma.infrastructure.repository.InstallationRepository;
import pl.wsb.terraforma.territory.entity.ZoneStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1InstallationRepositoryTest {

    @Autowired
    private InstallationRepository installations;

    @Test
    @DisplayName("P1 Jakie instalacje znajdują się w strefach o statusie IN_TRANSFORMATION, od najdawniej uruchomionej?")
    void p1InstallationsInZonesByStatus() {
        List<Installation> found =
                installations.findByZone_StatusOrderByCommissionedAtAsc(ZoneStatus.IN_TRANSFORMATION);

        assertThat(found).extracting(Installation::getName)
                .containsExactly("GE-01", "OX-03");
    }
}