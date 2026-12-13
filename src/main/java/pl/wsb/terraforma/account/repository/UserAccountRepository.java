package pl.wsb.terraforma.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.terraforma.account.domain.UserAccount;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
}
