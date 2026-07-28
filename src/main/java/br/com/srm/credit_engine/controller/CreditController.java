package br.com.srm.credit_engine.controller;

import br.com.srm.credit_engine.dto.CreateCreditRequest;
import br.com.srm.credit_engine.dto.CreateCreditResponse;
import br.com.srm.credit_engine.service.CreditService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@RestController
@RequestMapping("/credits")
public class CreditController {

    private final CreditService creditService;

    public CreditController(CreditService creditService) {
        this.creditService = creditService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateCreditResponse create(
            @Valid @RequestBody CreateCreditRequest request) {

        return creditService.create(request);
    }

    @GetMapping("/{id}")
    public CreateCreditResponse findById(
            @PathVariable UUID id) {

        return creditService.findById(id);
    }

    @GetMapping
    public Page<CreateCreditResponse> findAll(Pageable pageable) {

        return creditService.findAll(pageable);
    }
}