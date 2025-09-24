package SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.service;

import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.Account;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.AccountStatus;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.dto.request.CreateAccountRequest;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.dto.response.AccountDTO;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.exception.AccountNotFoundException;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.repository.AccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.DuplicateFormatFlagsException;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;

    @Transactional
    public AccountDTO createAccount(CreateAccountRequest request) {
        log.info("Creating new account for : {}", request.getAccountName());

        String accountNumber = generateAccountNumber();

        if(accountRepository.existsByAccountNumber(accountNumber)) {
            throw  new DuplicateFormatFlagsException("Account number already exists");
        }

        Account account = Account.builder()
                .accountName(accountNumber)
                .accountName(request.getAccountName())
                .balance(request.getInitialDeposit() != null ?
                        request.getInitialDeposit() : BigDecimal.ZERO)
                .build();

         accountRepository.save(account);

         log.info("Account created successfully:{}", accountNumber);

         return mapToDTO(account);

    }

    public AccountDTO getAccount(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found:" + accountNumber));

        return mapToDTO(account);
    }

    public List<AccountDTO> getAllActiveAccounts() {
        return accountRepository.findByStatus(AccountStatus.ACTIVE)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Transactional
    public  AccountDTO deposit(String accountNumber, BigDecimal amount) {
        log.info("Deposit {} to account {}", amount, accountNumber);
        Account account  = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found:" + accountNumber));

        account.deposit(amount);
        accountRepository.save(account);

        return  mapToDTO(account);
    }

    @Transactional
    public AccountDTO withdraw(String accountNumber, BigDecimal amount) {
        log.info("Withdraw {} from account {}", amount , accountNumber );

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found: " + accountNumber
                ));

        account.withdraw(amount);
        accountRepository.save(account);

        log.info("Withdrawal successful. New balance : {}", account.getBalance());
        return mapToDTO(account);
    }

    private  String generateAccountNumber() {
        return  "ACC-" + System.currentTimeMillis() % 1000000L;
    }

    private AccountDTO mapToDTO(Account account) {
        return  AccountDTO.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .accountName(account.getAccountName())
                .balance(account.getBalance())
                .status(account.getStatus().toString())
                .createDate(account.getCreateDate())
                .build();
    }
}
