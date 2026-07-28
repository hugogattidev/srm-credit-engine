package br.com.srm.credit_engine.mapper;

import br.com.srm.credit_engine.dto.CreateCreditRequest;
import br.com.srm.credit_engine.dto.CreateCreditResponse;
import br.com.srm.credit_engine.entity.Credit;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class CreditMapper {

    public Credit toEntity(CreateCreditRequest request) {

        Credit credit = new Credit();

        credit.setId(UUID.randomUUID());

        credit.setCustomerName(request.customerName());

        credit.setCustomerDocument(request.customerDocument());

        credit.setCreditValue(request.creditValue());

        credit.setNumberOfInstallments(request.numberOfInstallments());

        credit.setInterestRate(request.interestRate());

        credit.setInstallmentValue(
                calculateInstallmentValue(
                        request.creditValue(),
                        request.numberOfInstallments()));

        credit.setCreatedAt(LocalDateTime.now());

        return credit;
    }

    public CreateCreditResponse toResponse(Credit credit) {

        return new CreateCreditResponse(
                credit.getId(),
                credit.getCustomerName(),
                credit.getCustomerDocument(),
                credit.getCreditValue(),
                credit.getNumberOfInstallments(),
                credit.getInstallmentValue(),
                credit.getInterestRate(),
                credit.getCreatedAt()
        );
    }

    private BigDecimal calculateInstallmentValue(
            BigDecimal creditValue,
            Integer installments) {

        return creditValue.divide(
                BigDecimal.valueOf(installments),
                2,
                RoundingMode.HALF_UP
        );
    }
}