package br.com.srm.credit_engine.service;

import br.com.srm.credit_engine.dto.CreateCreditRequest;
import br.com.srm.credit_engine.dto.CreateCreditResponse;

public interface CreditService {

    CreateCreditResponse create(CreateCreditRequest request);

}