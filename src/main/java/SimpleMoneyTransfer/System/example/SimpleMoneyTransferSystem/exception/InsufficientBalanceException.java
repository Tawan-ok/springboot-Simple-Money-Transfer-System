package SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.exception;

public class InsufficientBalanceException extends RuntimeException{
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
