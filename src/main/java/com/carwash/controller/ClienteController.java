package com.carwash.controller;

import com.carwash.dto.request.ClienteRequest;
import com.carwash.dto.response.ClienteResponse;
import com.carwash.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
@RequiredArgsConstructor
@Tag(name = "Clientes", description = "Gestión de clientes del centro de lavado")
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping
    @Operation(summary = "Listar todos los clientes activos")
    public List<ClienteResponse> getAll() {
        return clienteService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle de un cliente")
    public ClienteResponse getById(@PathVariable Long id) {
        return clienteService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un nuevo cliente")
    public ClienteResponse create(@Valid @RequestBody ClienteRequest request) {
        return clienteService.create(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar información de un cliente")
    public ClienteResponse update(@PathVariable Long id, @Valid @RequestBody ClienteRequest request) {
        return clienteService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminación lógica de un cliente")
    public void delete(@PathVariable Long id) {
        clienteService.delete(id);
    }
}
