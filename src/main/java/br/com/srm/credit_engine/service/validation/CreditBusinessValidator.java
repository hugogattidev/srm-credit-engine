package br.com.srm.credit_engine.service.validation;

import br.com.srm.credit_engine.dto.CreateCreditRequest;
import br.com.srm.credit_engine.exception.BusinessException;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CreditBusinessValidator {

    public void validate(CreateCreditRequest request) {

        validateCreditValue(request);
        validateInstallments(request);
        validateInterestRate(request);
        validateCustomerDocument(request);
    }

    private void validateCreditValue(CreateCreditRequest request) {

        if (request.creditValue().compareTo(BigDecimal.valueOf(1_000_000)) > 0) {
            throw new BusinessException(
                    "Credit value cannot exceed R$ 1,000,000.00");
        }
    }

    private void validateInstallments(CreateCreditRequest request) {

        if (request.numberOfInstallments() < 1
                || request.numberOfInstallments() > 48) {

            throw new BusinessException(
                    "Number of installments must be between 1 and 48");
        }
    }

    private void validateInterestRate(CreateCreditRequest request) {

        if (request.interestRate().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException(
                    "Interest rate must be greater than zero");
        }
    }

    private void validateCustomerDocument(CreateCreditRequest request) {

        String document = request.customerDocument()
                .replaceAll("\\D", "");

        if (!(document.length() == 11 || document.length() == 14)) {
            throw new BusinessException(
                    "Customer document must contain 11 (CPF) or 14 (CNPJ) digits");
        }
    }
}