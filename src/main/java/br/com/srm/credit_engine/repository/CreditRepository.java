package br.com.srm.credit_engine.repository;

import br.com.srm.credit_engine.entity.Credit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CreditRepository extends JpaRepository<Credit, UUID> {
}