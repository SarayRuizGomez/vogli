package com.vogli.backend.service;

import com.vogli.backend.models.Compra;
import com.vogli.backend.repository.CompraRepository;
import com.vogli.backend.repository.ProductoRepository;
import com.vogli.backend.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CompraService {

    @Autowired
    private CompraRepository compraRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<Compra> listarCompras() {
        return compraRepository.findAll();
    }

    public Compra guardarCompra(Compra compra) {
        if (compra.getIdUsuario() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El id del usuario es obligatorio");
        }
        if (!usuarioRepository.existsById(compra.getIdUsuario())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el usuario indicado");
        }

        if (compra.getIdProducto() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El id del producto es obligatorio");
        }
        if (!productoRepository.existsById(compra.getIdProducto())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el producto indicado");
        }

        if (compra.getFechaCompra() == null) {
            compra.setFechaCompra(LocalDateTime.now());
        }

        return compraRepository.save(compra);
    }
}
