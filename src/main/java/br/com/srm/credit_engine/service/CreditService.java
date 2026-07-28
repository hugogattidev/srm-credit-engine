package br.com.srm.credit_engine.service;

import br.com.srm.credit_engine.dto.CreateCreditRequest;
import br.com.srm.credit_engine.dto.CreateCreditResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

public interface CreditService {

    CreateCreditResponse create(CreateCreditRequest request);
    CreateCreditResponse findById(UUID id);
    Page<CreateCreditResponse> findAll(Pageable pageable);

}