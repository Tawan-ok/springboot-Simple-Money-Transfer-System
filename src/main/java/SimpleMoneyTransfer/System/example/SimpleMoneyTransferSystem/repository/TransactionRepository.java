package SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.repository;

import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.Transaction;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.TransactionStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    Optional<Transaction> findByTransactionId(String transactionId);

    Page<Transaction> findByFromAccountIdOrToAccountId(
            Long fromAccountId, Long toAccountId, Pageable pageable
    );

    List<Transaction> findByStatusAndCreateDateBefore(
            TransactionStatus status, LocalDateTime dateTime
    );
}
