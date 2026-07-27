package br.com.srm.credit_engine.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateCreditRequest(

        @NotBlank(message = "Customer name is required")
        String customerName,

        @NotBlank(message = "Customer document is required")
        String customerDocument,

        @NotNull(message = "Credit value is required")
        @DecimalMin(value = "0.01", message = "Credit value must be greater than zero")
        BigDecimal creditValue,

        @NotNull(message = "Number of installments is required")
        @Min(value = 1, message = "Number of installments must be at least 1")
        Integer numberOfInstallments,

        @NotNull(message = "Interest rate is required")
        @DecimalMin(value = "0.01", message = "Interest rate must be greater than zero")
        BigDecimal interestRate

) {
}