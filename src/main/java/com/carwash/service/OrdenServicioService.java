package com.carwash.service;

import com.carwash.dto.request.OrdenServicioRequest;
import com.carwash.dto.response.OrdenServicioItemResponse;
import com.carwash.dto.response.OrdenServicioResponse;
import com.carwash.exception.BusinessException;
import com.carwash.exception.ResourceNotFoundException;
import com.carwash.models.*;
import com.carwash.models.enums.EstadoOrden;
import com.carwash.repository.OrdenServicioRepository;
import com.carwash.repository.ServicioRepository;
import com.carwash.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrdenServicioService {

    private final OrdenServicioRepository ordenServicioRepository;
    private final VehiculoRepository vehiculoRepository;
    private final ServicioRepository servicioRepository;
    private final VehiculoService vehiculoService;

    public List<OrdenServicioResponse> getAll() {
        return ordenServicioRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public OrdenServicioResponse getById(Long id) {
        OrdenServicio orden = ordenServicioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Orden no encontrada con id: " + id));
        return mapToResponse(orden);
    }

    @Transactional
    public OrdenServicioResponse create(OrdenServicioRequest request) {
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new BusinessException("No se puede crear una orden sin al menos un item");
        }

        Vehiculo vehiculo = vehiculoRepository.findById(request.getVehiculoId())
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo no encontrado con id: " + request.getVehiculoId()));

        OrdenServicio orden = OrdenServicio.builder()
                .vehiculo(vehiculo)
                .observaciones(request.getObservaciones())
                .estado(EstadoOrden.REGISTRADA)
                .items(new ArrayList<>())
                .build();

        for (OrdenServicioRequest.OrdenItemRequest itemReq : request.getItems()) {
            addItemToOrden(orden, itemReq);
        }

        return mapToResponse(ordenServicioRepository.save(orden));
    }

    @Transactional
    public OrdenServicioResponse updateEstado(Long id, EstadoOrden nuevoEstado) {
        OrdenServicio orden = ordenServicioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Orden no encontrada con id: " + id));

        if (!orden.getEstado().permiteTransicion(nuevoEstado)) {
            throw new BusinessException("No se permite la transición de " + orden.getEstado() + " a " + nuevoEstado);
        }

        orden.setEstado(nuevoEstado);
        if (nuevoEstado == EstadoOrden.FINALIZADA) {
            orden.setFechaFinalizacion(LocalDateTime.now());
        }

        return mapToResponse(ordenServicioRepository.save(orden));
    }

    @Transactional
    public OrdenServicioResponse addItem(Long id, OrdenServicioRequest.OrdenItemRequest itemReq) {
        OrdenServicio orden = ordenServicioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Orden no encontrada con id: " + id));

        if (orden.getEstado().esFinal()) {
            throw new BusinessException("No se pueden agregar items a una orden finalizada");
        }

        addItemToOrden(orden, itemReq);
        return mapToResponse(ordenServicioRepository.save(orden));
    }

    private void addItemToOrden(OrdenServicio orden, OrdenServicioRequest.OrdenItemRequest itemReq) {
        Servicio servicio = servicioRepository.findById(itemReq.getServicioId())
                .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado con id: " + itemReq.getServicioId()));

        // Regla 3: Calcular precioAplicado en el momento de la creación (precio histórico)
        BigDecimal precioAplicado = servicio.calcularPrecio(orden.getVehiculo());

        OrdenServicioItem item = OrdenServicioItem.builder()
                .servicio(servicio)
                .cantidad(itemReq.getCantidad())
                .precioAplicado(precioAplicado)
                .notas(itemReq.getNotas())
                .ordenServicio(orden)
                .build();

        orden.getItems().add(item);
    }

    public OrdenServicioResponse mapToResponse(OrdenServicio orden) {
        return OrdenServicioResponse.builder()
                .id(orden.getId())
                .numero(orden.getNumero())
                .fechaCreacion(orden.getFechaCreacion())
                .fechaFinalizacion(orden.getFechaFinalizacion())
                .estado(orden.getEstado())
                .observaciones(orden.getObservaciones())
                .vehiculo(vehiculoService.mapToResponse(orden.getVehiculo()))
                .items(orden.getItems().stream().map(this::mapToItemResponse).collect(Collectors.toList()))
                .total(orden.calcularTotal())
                .build();
    }

    private OrdenServicioItemResponse mapToItemResponse(OrdenServicioItem item) {
        return OrdenServicioItemResponse.builder()
                .id(item.getId())
                .servicioId(item.getServicio().getId())
                .servicioNombre(item.getServicio().getNombre())
                .cantidad(item.getCantidad())
                .precioAplicado(item.getPrecioAplicado())
                .subtotal(item.getSubtotal())
                .notas(item.getNotas())
                .build();
    }
}
