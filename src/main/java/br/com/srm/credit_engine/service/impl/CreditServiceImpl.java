package br.com.srm.credit_engine.service.impl;

import br.com.srm.credit_engine.dto.CreateCreditRequest;
import br.com.srm.credit_engine.dto.CreateCreditResponse;
import br.com.srm.credit_engine.entity.Credit;
import br.com.srm.credit_engine.exception.ResourceNotFoundException;
import br.com.srm.credit_engine.mapper.CreditMapper;
import br.com.srm.credit_engine.repository.CreditRepository;
import br.com.srm.credit_engine.service.CreditService;
import br.com.srm.credit_engine.service.validation.CreditBusinessValidator;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@Service
public class CreditServiceImpl implements CreditService {

    private final CreditRepository repository;
    private final CreditMapper mapper;
    private final CreditBusinessValidator validator;

    public CreditServiceImpl(
            CreditRepository repository,
            CreditMapper mapper,
            CreditBusinessValidator validator) {

        this.repository = repository;
        this.mapper = mapper;
        this.validator = validator;
    }

    @Override
    public CreateCreditResponse create(CreateCreditRequest request) {

        validator.validate(request);

        Credit credit = mapper.toEntity(request);

        Credit savedCredit = repository.save(credit);

        return mapper.toResponse(savedCredit);
    }

    @Override
    public CreateCreditResponse findById(UUID id) {

        Credit credit = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Credit not found with id: " + id));

        return mapper.toResponse(credit);
    }

    @Override
    public Page<CreateCreditResponse> findAll(Pageable pageable) {

        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }
}