package pl.wsb.terraforma.infrastructure;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.terraforma.infrastructure.entity.Installation;
import pl.wsb.terraforma.infrastructure.repository.InstallationRepository;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2InstallationRepositoryTest {

    @Autowired
    private InstallationRepository installations;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Dla których instalacji otwarto zgłoszenie serwisowe w podanym okresie? Każda tylko raz.")
    void p2InstallationsWithTicketsInPeriod() {
        List<Installation> found = installations.withTicketsOpenedBetween(
                LocalDateTime.of(2026, 11, 9, 0, 0),
                LocalDateTime.of(2026, 11, 10, 23, 59));

        assertThat(found).extracting(Installation::getName)
                .containsExactlyInAnyOrder("GE-01", "OX-03");
    }
}