package pl.wsb.terraforma.projects.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3ProjectInstallationRepositoryTest {

    @Autowired
    private ProjectInstallationRepository allocations;

    @Test
    @DisplayName("P3 Ile energii zużywają poszczególne projekty? Nazwa, liczba instalacji, zużycie w kWh, od największego.")
    void p3EnergyPerProject() {
        List<ProjectEnergy> rows = allocations.energyPerProject();

        assertThat(rows).hasSize(2);

        ProjectEnergy first = rows.get(0);
        assertThat(first.getProjectName()).isEqualTo("Podniesienie ciśnienia w Dolinie Marinera do 1000 Pa");
        assertThat(first.getInstallations()).isEqualTo(2);
        assertThat(first.getEnergyKwh()).isEqualByComparingTo(new BigDecimal("470000.00"));

        ProjectEnergy second = rows.get(1);
        assertThat(second.getInstallations()).isEqualTo(1);
        assertThat(second.getEnergyKwh()).isNull();
    }
}