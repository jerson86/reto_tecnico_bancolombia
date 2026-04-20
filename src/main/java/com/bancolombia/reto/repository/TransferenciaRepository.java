package com.bancolombia.reto.repository;

import com.bancolombia.reto.model.Transferencia;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface TransferenciaRepository extends ReactiveCrudRepository<Transferencia, Long> {
}
