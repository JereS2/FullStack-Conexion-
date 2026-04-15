package cl.duoc.venta.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import cl.duoc.venta.dto.ProductoDTO;
import cl.duoc.venta.model.Venta;
import cl.duoc.venta.repository.VentaRepository;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class VentaService {

    @Autowired
    private VentaRepository repositorio;

    @Autowired
    private WebClient webcliente;

    public Venta registrarVenta(Venta venta){
        return repositorio.save(venta);
    }

    public Venta buscarVentaPorId(Long id){
        return repositorio.findById(id).orElse(null);

    }

    public Double calcularTotalVenta(Long id){
        Venta v = buscarVentaPorId(id);
        ProductoDTO producto = webcliente
        .get().uri("/api/v0/productos/{id}", v.getIdProducto())
        .retrieve()
        .bodyToMono(ProductoDTO.class)
        .block();

        return v.getCantidad() * producto.getPrecio();    
    }

}
