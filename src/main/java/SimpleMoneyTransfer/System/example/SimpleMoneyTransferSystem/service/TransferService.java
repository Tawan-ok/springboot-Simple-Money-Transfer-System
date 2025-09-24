package SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.service;

import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.Account;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.Transaction;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.TransactionStatus;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.TransactionType;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.dto.request.TransferRequest;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.dto.response.TransferResponse;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.exception.AccountNotFoundException;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.exception.InsufficientBalanceException;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.repository.AccountRepository;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class TransferService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @Transactional()
    public TransferResponse transfer(TransferRequest request) {

        log.info("Processing transfer from {} to {} amount: {}",
                request.getFromAccount(), request.getToAccount(), request.getAmount());

        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }

        Account fromAccount = accountRepository
                .findByAccountNumber(request.getFromAccount())
                .orElseThrow(() -> new AccountNotFoundException(
                        "Source account not found: " + request.getFromAccount()));

        Account toAccount = accountRepository
                .findByAccountNumber(request.getToAccount())
                .orElseThrow(() -> new AccountNotFoundException(
                        "Target account not found: " + request.getToAccount()));

        if (fromAccount.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException(
                    "Insufficient balance in account: " + request.getFromAccount());
        }

        String transactionId = UUID.randomUUID().toString();
        Transaction transaction = Transaction.builder()
                .transactionId(transactionId)
                .fromAccount(fromAccount)
                .toAccount(toAccount)
                .amount(request.getAmount())
                .type(TransactionType.TRANSFER)
                .status(TransactionStatus.PENDING)
                .description(request.getDescription())
                .build();

        transaction = transactionRepository.save(transaction);

        try {
            // Perform transfer
            fromAccount.withdraw(request.getAmount());
            toAccount.deposit(request.getAmount());

            // Save accounts
            accountRepository.save(fromAccount);
            accountRepository.save(toAccount);

            // Update transaction status
            transaction.setStatus(TransactionStatus.COMPLETED);
            transactionRepository.save(transaction);

            log.info("Transfer completed successfully: {}", transactionId);

            return TransferResponse.builder()
                    .transactionId(transactionId)
                    .status("SUCCESS")
                    .message("Transfer completed successfully")
                    .fromBalance(fromAccount.getBalance())
                    .toBalance(toAccount.getBalance())
                    .build();

        } catch (Exception e) {
            // Rollback transaction status
            transaction.setStatus(TransactionStatus.FAILED);
            transactionRepository.save(transaction);

            log.error("Transfer failed: {}", e.getMessage());
            throw e;
        }
    }
}
