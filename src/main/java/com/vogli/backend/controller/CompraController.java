package com.vogli.backend.controller;

import com.vogli.backend.models.Compra;
import com.vogli.backend.service.CompraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compras")
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})
public class CompraController {

    @Autowired
    private CompraService compraService;

    @GetMapping
    public List<Compra> listarCompras() {
        return compraService.listarCompras();
    }

    @PostMapping
    public Compra guardarCompra(@RequestBody Compra compra) {
        return compraService.guardarCompra(compra);
    }
}