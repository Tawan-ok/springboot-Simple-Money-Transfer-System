package SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateAccountRequest {
    @NotBlank(message = "Account name is required")
    private String accountName;
    @PositiveOrZero(message = "Initial deposit must be positive")
    private BigDecimal initialDeposit;
}
