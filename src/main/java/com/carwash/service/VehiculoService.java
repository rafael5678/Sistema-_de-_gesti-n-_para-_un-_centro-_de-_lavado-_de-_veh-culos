package com.carwash.service;

import com.carwash.dto.request.VehiculoRequest;
import com.carwash.dto.response.VehiculoResponse;
import com.carwash.exception.BusinessException;
import com.carwash.exception.ResourceNotFoundException;
import com.carwash.models.Cliente;
import com.carwash.models.Vehiculo;
import com.carwash.repository.ClienteRepository;
import com.carwash.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VehiculoService {

    private final VehiculoRepository vehiculoRepository;
    private final ClienteRepository clienteRepository;

    public List<VehiculoResponse> getByCliente(Long clienteId) {
        return vehiculoRepository.findByClienteId(clienteId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public VehiculoResponse getById(Long id) {
        Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo no encontrado con id: " + id));
        return mapToResponse(vehiculo);
    }

    @Transactional
    public VehiculoResponse create(Long clienteId, VehiculoRequest request) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con id: " + clienteId));

        if (vehiculoRepository.findByPlaca(request.getPlaca()).isPresent()) {
            throw new BusinessException("Ya existe un vehículo con la placa: " + request.getPlaca());
        }

        Vehiculo vehiculo = Vehiculo.builder()
                .placa(request.getPlaca())
                .marca(request.getMarca())
                .modelo(request.getModelo())
                .anio(request.getAnio())
                .color(request.getColor())
                .tipo(request.getTipo())
                .cliente(cliente)
                .build();

        return mapToResponse(vehiculoRepository.save(vehiculo));
    }

    public VehiculoResponse mapToResponse(Vehiculo vehiculo) {
        return VehiculoResponse.builder()
                .id(vehiculo.getId())
                .placa(vehiculo.getPlaca())
                .marca(vehiculo.getMarca())
                .modelo(vehiculo.getModelo())
                .anio(vehiculo.getAnio())
                .color(vehiculo.getColor())
                .tipo(vehiculo.getTipo())
                .clienteId(vehiculo.getCliente().getId())
                .build();
    }
}
