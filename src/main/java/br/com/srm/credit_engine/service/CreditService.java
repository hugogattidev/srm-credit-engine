package br.com.srm.credit_engine.service;

import br.com.srm.credit_engine.dto.CreateCreditRequest;
import br.com.srm.credit_engine.entity.Credit;

public interface CreditService {

    Credit create(CreateCreditRequest request);

}