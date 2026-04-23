package com.carwash.controller;

import com.carwash.dto.request.OrdenServicioRequest;
import com.carwash.dto.response.OrdenServicioResponse;
import com.carwash.models.enums.EstadoOrden;
import com.carwash.service.OrdenServicioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/ordenes")
@RequiredArgsConstructor
@Tag(name = "Órdenes", description = "Gestión de órdenes de servicio")
public class OrdenServicioController {

    private final OrdenServicioService ordenServicioService;

    @GetMapping
    @Operation(summary = "Listar todas las órdenes")
    public List<OrdenServicioResponse> getAll() {
        return ordenServicioService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle completo de una orden")
    public OrdenServicioResponse getById(@PathVariable Long id) {
        return ordenServicioService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear una nueva orden de servicio")
    public OrdenServicioResponse create(@Valid @RequestBody OrdenServicioRequest request) {
        return ordenServicioService.create(request);
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Cambiar el estado de una orden")
    public OrdenServicioResponse updateEstado(@PathVariable Long id, @RequestBody Map<String, String> body) {
        EstadoOrden nuevoEstado = EstadoOrden.valueOf(body.get("estado"));
        return ordenServicioService.updateEstado(id, nuevoEstado);
    }

    @PostMapping("/{id}/items")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Agregar un item a una orden existente")
    public OrdenServicioResponse addItem(@PathVariable Long id, @Valid @RequestBody OrdenServicioRequest.OrdenItemRequest itemReq) {
        return ordenServicioService.addItem(id, itemReq);
    }
}
