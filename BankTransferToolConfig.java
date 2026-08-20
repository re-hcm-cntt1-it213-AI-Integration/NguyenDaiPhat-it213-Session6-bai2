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
public class BankTransferToolConfig {

    private static final Logger log = LoggerFactory.getLogger(BankTransferToolConfig.class);
    private static final double MOCK_INITIAL_BALANCE = 5000000.0; // 5,000,000 VND

    @Bean
    @Description("Executes bank transfer transactions between internal accounts. Validates account balances before committing.")
    public Function<TransferRequest, TransferResponse> bankTransferTool() {
        return request -> {
            log.info("[BANK TOOL] Executing function with params -> From: {}, To: {}, Amount: {}, Description: {}",
                    request.getFromAccountNumber(), request.getToAccountNumber(), request.getAmount(), request.getDescription());

            if (request.getAmount() <= 0) {
                return new TransferResponse(
                        "FAILED",
                        null,
                        "Transfer transaction failed: Amount must be greater than zero.",
                        MOCK_INITIAL_BALANCE
                );
            }

            if (request.getAmount() > MOCK_INITIAL_BALANCE) {
                log.warn("[BANK TOOL] Insufficient funds in account: {}. Available: {}, Requested: {}",
                        request.getFromAccountNumber(), MOCK_INITIAL_BALANCE, request.getAmount());
                return new TransferResponse(
                        "FAILED",
                        null,
                        "Transfer transaction failed: Insufficient funds in account " + request.getFromAccountNumber(),
                        MOCK_INITIAL_BALANCE
                );
            }

            double finalBalance = MOCK_INITIAL_BALANCE - request.getAmount();
            String generatedTxnId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

            log.info("[BANK TOOL] Transaction completed. TxID: {}, Remaining Balance: {}", generatedTxnId, finalBalance);

            return new TransferResponse(
                    "SUCCESS",
                    generatedTxnId,
                    "Successfully transferred " + request.getAmount() + " to " + request.getToAccountNumber(),
                    finalBalance
            );
        };
    }
}