package SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.config;

import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.Account;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.AccountStatus;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final AccountRepository accountRepository;

    @Override
    public void run(String... args) throws Exception {
        log.info("Initializing sample data...");

        // Create sample accounts
        Account account1 = Account.builder()
                .accountNumber("ACC-1001")
                .accountName("John Doe")
                .balance(new BigDecimal("10000.00"))
                .status(AccountStatus.ACTIVE)
                .build();

        Account account2 = Account.builder()
                .accountNumber("ACC-1002")
                .accountName("Jane Smith")
                .balance(new BigDecimal("5000.00"))
                .status(AccountStatus.ACTIVE)
                .build();

        Account account3 = Account.builder()
                .accountNumber("ACC-1003")
                .accountName("Bob Johnson")
                .balance(new BigDecimal("2500.00"))
                .status(AccountStatus.ACTIVE)
                .build();

        accountRepository.save(account1);
        accountRepository.save(account2);
        accountRepository.save(account3);

        log.info("Sample data initialized successfully!");
        log.info("Created {} accounts", accountRepository.count());
    }
}