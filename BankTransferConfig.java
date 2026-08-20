package com.example.banking.config;

import com.example.banking.dto.TransferRequest;
import com.example.banking.dto.TransferResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.util.UUID;
import java.util.function.Function;

@Configuration
public class BankTransferConfig {

    private static final Logger log = LoggerFactory.getLogger(BankTransferConfig.class);
    private static final double MOCK_BALANCE = 50000.0;

    @Bean
    @Description("Execute a bank transfer from a source account to a target account. This tool checks the balance of the source account before processing the deduction.")
    public Function<TransferRequest, TransferResponse> bankTransferTool() {
        return request -> {
            log.info("Processing transfer request: From {} to {}, Amount: {}", 
                    request.getFromAccountId(), request.getToAccountId(), request.getAmount());

            if (request.getAmount() <= 0) {
                return new TransferResponse(null, "FAILED", "Invalid amount. Must be greater than 0.");
            }

            if (MOCK_BALANCE < request.getAmount()) {
                log.warn("Transfer failed: Insufficient balance. Available: {}, Requested: {}", MOCK_BALANCE, request.getAmount());
                return new TransferResponse(null, "FAILED", "Insufficient balance. Available balance is " + MOCK_BALANCE);
            }

            String txId = UUID.randomUUID().toString();
            log.info("Transfer successful. Transaction ID: {}", txId);
            return new TransferResponse(txId, "SUCCESS", "Transfer of " + request.getAmount() + " completed successfully.");
        };
    }
}