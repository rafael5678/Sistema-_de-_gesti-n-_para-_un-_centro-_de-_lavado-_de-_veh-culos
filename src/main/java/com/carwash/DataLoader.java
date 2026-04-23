package com.carwash;

import com.carwash.models.*;
import com.carwash.models.enums.EstadoOrden;
import com.carwash.models.enums.TipoVehiculo;
import com.carwash.models.strategy.PrecioFijo;
import com.carwash.models.strategy.PrecioPorTipoVehiculo;
import com.carwash.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final ClienteRepository clienteRepository;
    private final VehiculoRepository vehiculoRepository;
    private final ServicioRepository servicioRepository;
    private final OrdenServicioRepository ordenServicioRepository;

    @Override
    public void run(String... args) throws Exception {
        if (clienteRepository.count() > 0) return;

        // 1. Clientes
        Cliente c1 = Cliente.builder().nombre("Juan").apellido("Perez").telefono("123456").email("juan@mail.com").documento("11111").build();
        Cliente c2 = Cliente.builder().nombre("Maria").apellido("Gomez").telefono("654321").email("maria@mail.com").documento("22222").build();
        clienteRepository.save(c1);
        clienteRepository.save(c2);

        // 2. Vehículos
        Vehiculo v1 = Vehiculo.builder().placa("ABC-123").marca("Toyota").modelo("Corolla").anio(2022).color("Rojo").tipo(TipoVehiculo.SEDAN).cliente(c1).build();
        Vehiculo v2 = Vehiculo.builder().placa("XYZ-789").marca("Mazda").modelo("CX-5").anio(2023).color("Gris").tipo(TipoVehiculo.SUV).cliente(c1).build();
        Vehiculo v3 = Vehiculo.builder().placa("MOT-001").marca("Yamaha").modelo("R1").anio(2021).color("Azul").tipo(TipoVehiculo.MOTO).cliente(c2).build();
        Vehiculo v4 = Vehiculo.builder().placa("BUS-100").marca("Mercedes").modelo("Sprinter").anio(2020).color("Blanco").tipo(TipoVehiculo.BUS).cliente(c2).build();
        vehiculoRepository.save(v1);
        vehiculoRepository.save(v2);
        vehiculoRepository.save(v3);
        vehiculoRepository.save(v4);

        // 3. Servicios
        LavadoBasico s1 = new LavadoBasico();
        s1.setNombre("Lavado Básico");
        s1.setDescripcion("Lavado exterior y aspirado");
        s1.setEstrategiaPrecio(new PrecioFijo(new BigDecimal("15000")));
        s1.setIncluyeAspirado(true);
        servicioRepository.save(s1);

        LavadoPremium s2 = new LavadoPremium();
        s2.setNombre("Lavado Premium");
        s2.setDescripcion("Lavado profundo con cera");
        s2.setEstrategiaPrecio(new PrecioPorTipoVehiculo(new BigDecimal("20000")));
        s2.setIncluyeEnceramiento(true);
        s2.setIncluyeAromatizante(true);
        servicioRepository.save(s2);

        Polichado s3 = new Polichado();
        s3.setNombre("Polichado");
        s3.setDescripcion("Polichado de carrocería");
        s3.setEstrategiaPrecio(new PrecioPorTipoVehiculo(new BigDecimal("50000")));
        s3.setNumeroPasos(3);
        s3.setTipoProducto("Cera 3M");
        servicioRepository.save(s3);

        Desinfeccion s4 = new Desinfeccion();
        s4.setNombre("Desinfección");
        s4.setDescripcion("Desinfección con ozono");
        s4.setEstrategiaPrecio(new PrecioFijo(new BigDecimal("10000")));
        s4.setProductoUtilizado("Ozono");
        servicioRepository.save(s4);

        CambioAceite s5 = new CambioAceite();
        s5.setNombre("Cambio de Aceite");
        s5.setDescripcion("Cambio de aceite y filtro");
        s5.setEstrategiaPrecio(new PrecioFijo(new BigDecimal("120000")));
        s5.setMarcaAceite("Mobil 1");
        s5.setLitros(4.0);
        servicioRepository.save(s5);

        // 4. Orden completa
        OrdenServicio orden = OrdenServicio.builder()
                .vehiculo(v1)
                .observaciones("Cliente de prueba")
                .estado(EstadoOrden.REGISTRADA)
                .items(new ArrayList<>())
                .build();

        OrdenServicioItem item1 = OrdenServicioItem.builder()
                .servicio(s1)
                .cantidad(1)
                .precioAplicado(s1.calcularPrecio(v1))
                .ordenServicio(orden)
                .build();
        
        orden.getItems().add(item1);
        ordenServicioRepository.save(orden);
    }
}
