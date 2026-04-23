package com.carwash.repository;

import com.carwash.models.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PagoRepository extends JpaRepository<Pago, Long> {
    List<Pago> findByOrdenServicioId(Long ordenServicioId);
}
