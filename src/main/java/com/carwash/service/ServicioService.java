package com.carwash.service;

import com.carwash.dto.request.ServicioRequest;
import com.carwash.dto.response.ServicioResponse;
import com.carwash.exception.ResourceNotFoundException;
import com.carwash.models.*;
import com.carwash.repository.ServicioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServicioService {

    private final ServicioRepository servicioRepository;

    public List<ServicioResponse> getAll() {
        return servicioRepository.findByActivoTrue().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ServicioResponse getById(Long id) {
        Servicio servicio = servicioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado con id: " + id));
        return mapToResponse(servicio);
    }

    @Transactional
    public ServicioResponse create(ServicioRequest request) {
        Servicio servicio;
        switch (request.getTipoServicio()) {
            case "LAVADO_BASICO":
                LavadoBasico lb = new LavadoBasico();
                lb.setIncluyeAspirado(request.getIncluyeAspirado() != null && request.getIncluyeAspirado());
                servicio = lb;
                break;
            case "LAVADO_PREMIUM":
                LavadoPremium lp = new LavadoPremium();
                lp.setIncluyeEnceramiento(request.getIncluyeEnceramiento() != null && request.getIncluyeEnceramiento());
                lp.setIncluyeAromatizante(request.getIncluyeAromatizante() != null && request.getIncluyeAromatizante());
                servicio = lp;
                break;
            case "POLICHADO":
                Polichado p = new Polichado();
                p.setNumeroPasos(request.getNumeroPasos() != null ? request.getNumeroPasos() : 1);
                p.setTipoProducto(request.getTipoProducto());
                servicio = p;
                break;
            case "DESINFECCION":
                Desinfeccion d = new Desinfeccion();
                d.setProductoUtilizado(request.getProductoUtilizado());
                d.setRecargoPorTamanio(request.getRecargoPorTamanio());
                servicio = d;
                break;
            case "CAMBIO_ACEITE":
                CambioAceite ca = new CambioAceite();
                ca.setMarcaAceite(request.getMarcaAceite());
                ca.setLitros(request.getLitros() != null ? request.getLitros() : 0.0);
                servicio = ca;
                break;
            default:
                throw new IllegalArgumentException("Tipo de servicio no válido: " + request.getTipoServicio());
        }

        servicio.setNombre(request.getNombre());
        servicio.setDescripcion(request.getDescripcion());
        servicio.setEstrategiaPrecio(request.getEstrategiaPrecio());
        servicio.setActivo(true);

        return mapToResponse(servicioRepository.save(servicio));
    }

    @Transactional
    public ServicioResponse update(Long id, ServicioRequest request) {
        Servicio servicio = servicioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado con id: " + id));
        
        servicio.setNombre(request.getNombre());
        servicio.setDescripcion(request.getDescripcion());
        if (request.getEstrategiaPrecio() != null) {
            servicio.setEstrategiaPrecio(request.getEstrategiaPrecio());
        }
        
        // Update specific fields based on class
        if (servicio instanceof LavadoBasico lb && request.getIncluyeAspirado() != null) {
            lb.setIncluyeAspirado(request.getIncluyeAspirado());
        } else if (servicio instanceof LavadoPremium lp) {
            if (request.getIncluyeEnceramiento() != null) lp.setIncluyeEnceramiento(request.getIncluyeEnceramiento());
            if (request.getIncluyeAromatizante() != null) lp.setIncluyeAromatizante(request.getIncluyeAromatizante());
        } else if (servicio instanceof Polichado p) {
            if (request.getNumeroPasos() != null) p.setNumeroPasos(request.getNumeroPasos());
            if (request.getTipoProducto() != null) p.setTipoProducto(request.getTipoProducto());
        } else if (servicio instanceof Desinfeccion d) {
            if (request.getProductoUtilizado() != null) d.setProductoUtilizado(request.getProductoUtilizado());
            if (request.getRecargoPorTamanio() != null) d.setRecargoPorTamanio(request.getRecargoPorTamanio());
        } else if (servicio instanceof CambioAceite ca) {
            if (request.getMarcaAceite() != null) ca.setMarcaAceite(request.getMarcaAceite());
            if (request.getLitros() != null) ca.setLitros(request.getLitros());
        }

        return mapToResponse(servicioRepository.save(servicio));
    }

    public ServicioResponse mapToResponse(Servicio servicio) {
        return ServicioResponse.builder()
                .id(servicio.getId())
                .nombre(servicio.getNombre())
                .descripcion(servicio.getDescripcion())
                .activo(servicio.isActivo())
                .tipoServicio(servicio.getClass().getSimpleName())
                .precioDescripcion(servicio.getEstrategiaPrecio() != null ? servicio.getEstrategiaPrecio().getDescripcion() : "Sin precio definido")
                .build();
    }
}
