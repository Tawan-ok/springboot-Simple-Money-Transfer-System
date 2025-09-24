package SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.controller;

import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.dto.request.CreateAccountRequest;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.dto.response.AccountDTO;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountDTO> createAccount(@Valid @RequestBody CreateAccountRequest request) {
        AccountDTO account = accountService.createAccount(request);
        return new ResponseEntity<>(account, HttpStatus.CREATED);
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountDTO> getAccount(@PathVariable String accountNumber) {
        AccountDTO account = accountService.getAccount(accountNumber);
        return ResponseEntity.ok(account);
    }

    @GetMapping
    public ResponseEntity<List<AccountDTO>> getAllAccounts() {
        List<AccountDTO> accounts = accountService.getAllActiveAccounts();
        return ResponseEntity.ok(accounts);
    }

    @PostMapping("/{accountNumber}/deposit")
    public ResponseEntity<AccountDTO> deposit(
            @PathVariable String accountNumber,
            @RequestBody Map<String, BigDecimal> request) {

        BigDecimal amount = request.get("amount");
        AccountDTO account = accountService.deposit(accountNumber, amount);
        return ResponseEntity.ok(account);
    }

    @PostMapping("/{accountNumber}/withdraw")
    public ResponseEntity<AccountDTO> withdraw(
            @PathVariable String accountNumber,
            @RequestBody Map<String, BigDecimal> request) {

        BigDecimal amount = request.get("amount");
        AccountDTO account = accountService.withdraw(accountNumber, amount);
        return ResponseEntity.ok(account);
    }
}