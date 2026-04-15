package cl.duoc.venta.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.venta.model.Venta;
import cl.duoc.venta.service.VentaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/api/v0/ventas")
public class VentaController {

    @Autowired
    private VentaService servicio;

    @PostMapping
    public ResponseEntity<Venta> registarVenta(@RequestBody Venta venta){
        Venta v = servicio.registrarVenta(venta);
        if(v == null){
            return ResponseEntity.status(400).body(null);
        }
        return ResponseEntity.status(201).body(v);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Venta> buscarVentaPorId(@PathVariable Long id){
        Venta v = servicio.buscarVentaPorId(id);
        if(v == null){
            return ResponseEntity.status(204).body(null);
        }
        return ResponseEntity.status(200).body(v);
    }

    @GetMapping("/{id}/total")
    public ResponseEntity<Double> calcularTotalVenta(@PathVariable Long id){
        Double total = servicio.calcularTotalVenta(id);
        return ResponseEntity.status(200).body(total);
    }



}

