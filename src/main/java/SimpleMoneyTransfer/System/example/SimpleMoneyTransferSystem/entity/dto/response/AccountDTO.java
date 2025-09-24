package SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class AccountDTO {
    private Long id;
    private String accountNumber;
    private String accountName;
    private BigDecimal balance;
    private String status;
    private LocalDateTime createDate;
}
