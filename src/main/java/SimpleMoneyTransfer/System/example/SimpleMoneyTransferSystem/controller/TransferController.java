package SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.controller;

import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.dto.request.TransferRequest;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.entity.dto.response.TransferResponse;
import SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem.service.TransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService transferService;

    @PostMapping
    public ResponseEntity<TransferResponse> transfer(@Valid @RequestBody TransferRequest request) {
        TransferResponse response = transferService.transfer(request);
        return ResponseEntity.ok(response);
    }
}