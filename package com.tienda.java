package com.tienda.controller;

import com.tienda.model.Carrito;
import com.tienda.service.CarritoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carrito")
@CrossOrigin
public class CarritoController {

    private final CarritoService service;

    public CarritoController(CarritoService service){
        this.service=service;
    }

    @PostMapping
    public Carrito agregar(@RequestBody Carrito c){
        return service.agregar(c);
    }

    @GetMapping
    public List<Carrito> listar(){
        return service.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
