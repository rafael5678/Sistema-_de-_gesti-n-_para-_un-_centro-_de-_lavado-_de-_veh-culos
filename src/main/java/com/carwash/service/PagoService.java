package com.carwash.service;

import com.carwash.dto.request.PagoRequest;
import com.carwash.dto.response.PagoResponse;
import com.carwash.exception.BusinessException;
import com.carwash.exception.ResourceNotFoundException;
import com.carwash.models.OrdenServicio;
import com.carwash.models.Pago;
import com.carwash.models.enums.EstadoOrden;
import com.carwash.repository.OrdenServicioRepository;
import com.carwash.repository.PagoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PagoService {

    private final PagoRepository pagoRepository;
    private final OrdenServicioRepository ordenServicioRepository;

    public List<PagoResponse> getByOrden(Long ordenId) {
        return pagoRepository.findByOrdenServicioId(ordenId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public PagoResponse create(Long ordenId, PagoRequest request) {
        OrdenServicio orden = ordenServicioRepository.findById(ordenId)
                .orElseThrow(() -> new ResourceNotFoundException("Orden no encontrada con id: " + ordenId));

        // Regla 5: Solo se puede pagar una orden en estado FINALIZADA o ENTREGADA
        if (orden.getEstado() != EstadoOrden.FINALIZADA && orden.getEstado() != EstadoOrden.ENTREGADA) {
            throw new BusinessException("Solo se pueden registrar pagos para órdenes FINALIZADAS o ENTREGADAS. Estado actual: " + orden.getEstado());
        }

        BigDecimal totalOrden = orden.calcularTotal();
        BigDecimal pagado = pagoRepository.findByOrdenServicioId(ordenId).stream()
                .map(Pago::getMonto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        BigDecimal pendiente = totalOrden.subtract(pagado);

        // Regla 4: Un Pago no puede superar el total pendiente de la orden
        if (request.getMonto().compareTo(pendiente) > 0) {
            throw new BusinessException("El monto del pago ($" + request.getMonto() + ") supera el saldo pendiente ($" + pendiente + ")");
        }

        Pago pago = Pago.builder()
                .monto(request.getMonto())
                .metodoPago(request.getMetodoPago())
                .referencia(request.getReferencia())
                .confirmado(true) // Por defecto confirmado para este ejemplo
                .ordenServicio(orden)
                .build();

        return mapToResponse(pagoRepository.save(pago));
    }

    public PagoResponse mapToResponse(Pago pago) {
        return PagoResponse.builder()
                .id(pago.getId())
                .monto(pago.getMonto())
                .metodoPago(pago.getMetodoPago())
                .fechaPago(pago.getFechaPago())
                .referencia(pago.getReferencia())
                .confirmado(pago.isConfirmado())
                .ordenId(pago.getOrdenServicio().getId())
                .build();
    }
}
