package br.com.srm.credit_engine.service.impl;

import br.com.srm.credit_engine.dto.CreateCreditRequest;
import br.com.srm.credit_engine.entity.Credit;
import br.com.srm.credit_engine.repository.CreditRepository;
import br.com.srm.credit_engine.service.CreditService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class CreditServiceImpl implements CreditService {

    private final CreditRepository repository;

    public CreditServiceImpl(CreditRepository repository) {
        this.repository = repository;
    }

    @Override
    public Credit create(CreateCreditRequest request) {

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
                        request.numberOfInstallments()
                )
        );

        credit.setCreatedAt(LocalDateTime.now());

        return repository.save(credit);
    }

    private BigDecimal calculateInstallmentValue(BigDecimal creditValue, Integer installments) {
        return creditValue.divide(
                BigDecimal.valueOf(installments),
                2,
                RoundingMode.HALF_UP
        );
    }
}