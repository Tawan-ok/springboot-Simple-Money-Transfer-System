package SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.repository;

import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.Account;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.AccountStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountNumber(String accountNumber);
    List<Account> findByStatus(AccountStatus status);
    @Query("SELECT a FROM Account a WHERE a.balance >= : minBalance")
    List<Account> findAccountWithMinBalance(BigDecimal minBalance);

    boolean existsByAccountNumber(String accountNumber);
}
