package SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.exception;

public class AccountNotFoundException extends RuntimeException{
    public AccountNotFoundException(String message) {
        super(message);
    }
}
