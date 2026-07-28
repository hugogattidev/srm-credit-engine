package br.com.srm.credit_engine.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record CreateCreditResponse(

        UUID id,

        String customerName,

        String customerDocument,

        BigDecimal creditValue,

        Integer numberOfInstallments,

        BigDecimal installmentValue,

        BigDecimal interestRate,

        LocalDateTime createdAt

) {
}