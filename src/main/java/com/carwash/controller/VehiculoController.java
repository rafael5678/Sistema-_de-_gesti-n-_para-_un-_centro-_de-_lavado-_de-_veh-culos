package com.carwash.controller;

import com.carwash.dto.request.VehiculoRequest;
import com.carwash.dto.response.VehiculoResponse;
import com.carwash.service.VehiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Tag(name = "Vehículos", description = "Gestión de vehículos por cliente")
public class VehiculoController {

    private final VehiculoService vehiculoService;

    @GetMapping("/clientes/{clienteId}/vehiculos")
    @Operation(summary = "Listar vehículos de un cliente")
    public List<VehiculoResponse> getByCliente(@PathVariable Long clienteId) {
        return vehiculoService.getByCliente(clienteId);
    }

    @GetMapping("/vehiculos/{id}")
    @Operation(summary = "Obtener detalle de un vehículo")
    public VehiculoResponse getById(@PathVariable Long id) {
        return vehiculoService.getById(id);
    }

    @PostMapping("/clientes/{clienteId}/vehiculos")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un vehículo para un cliente")
    public VehiculoResponse create(@PathVariable Long clienteId, @Valid @RequestBody VehiculoRequest request) {
        return vehiculoService.create(clienteId, request);
    }
}
