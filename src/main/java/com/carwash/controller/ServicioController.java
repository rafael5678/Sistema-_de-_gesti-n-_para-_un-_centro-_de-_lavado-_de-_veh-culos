package com.carwash.controller;

import com.carwash.dto.request.ServicioRequest;
import com.carwash.dto.response.ServicioResponse;
import com.carwash.service.ServicioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/servicios")
@RequiredArgsConstructor
@Tag(name = "Servicios", description = "Catálogo de servicios ofrecidos")
public class ServicioController {

    private final ServicioService servicioService;

    @GetMapping
    @Operation(summary = "Listar todos los servicios activos")
    public List<ServicioResponse> getAll() {
        return servicioService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle de un servicio")
    public ServicioResponse getById(@PathVariable Long id) {
        return servicioService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear un nuevo servicio")
    public ServicioResponse create(@Valid @RequestBody ServicioRequest request) {
        return servicioService.create(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un servicio existente")
    public ServicioResponse update(@PathVariable Long id, @Valid @RequestBody ServicioRequest request) {
        return servicioService.update(id, request);
    }
}
