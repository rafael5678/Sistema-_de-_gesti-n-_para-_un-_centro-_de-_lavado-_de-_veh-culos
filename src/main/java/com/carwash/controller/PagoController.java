package com.carwash.controller;

import com.carwash.dto.request.PagoRequest;
import com.carwash.dto.response.PagoResponse;
import com.carwash.service.PagoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ordenes/{ordenId}/pagos")
@RequiredArgsConstructor
@Tag(name = "Pagos", description = "Gestión de pagos por orden")
public class PagoController {

    private final PagoService pagoService;

    @GetMapping
    @Operation(summary = "Listar pagos de una orden")
    public List<PagoResponse> getByOrden(@PathVariable Long ordenId) {
        return pagoService.getByOrden(ordenId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un pago para una orden")
    public PagoResponse create(@PathVariable Long ordenId, @Valid @RequestBody PagoRequest request) {
        return pagoService.create(ordenId, request);
    }
}
