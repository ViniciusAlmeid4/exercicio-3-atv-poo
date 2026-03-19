package com.cesu.Pedido.controller;

import com.cesu.Pedido.model.Pedido;
import com.cesu.Pedido.services.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService ps;

    @GetMapping("/{id}")
    public Optional<Pedido> get(@PathVariable Long id) {
        return ps.get(id);
    }

    @GetMapping("/")
    public List<Pedido> getAll() {
        return ps.getAll();
    }

    @PostMapping()
    public ResponseEntity<Pedido> create(@RequestBody Pedido p) {
        Pedido create = ps.create(p);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(create.getId()).toUri();
        return ResponseEntity.created(uri).body(create);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ps.delete(id);
        return ResponseEntity.noContent().build();
    }
}
