package spring_boot.session10btth2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring_boot.session10btth2.model.entity.UserAccount;

import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByUserId(Long userId);
}
