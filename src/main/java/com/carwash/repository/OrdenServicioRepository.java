package com.carwash.repository;

import com.carwash.models.OrdenServicio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OrdenServicioRepository extends JpaRepository<OrdenServicio, Long> {
    Optional<OrdenServicio> findByNumero(String numero);
}
