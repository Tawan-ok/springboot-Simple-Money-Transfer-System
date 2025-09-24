package SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@Builder
public class TransferResponse {
    private String transactionId;
    private String status;
    private String message;
    private BigDecimal fromBalance;
    private BigDecimal toBalance;
}
