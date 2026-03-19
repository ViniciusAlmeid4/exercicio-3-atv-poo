package com.cesu.Pedido.services;

import com.cesu.Pedido.model.Pedido;
import com.cesu.Pedido.repositories.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {
    @Autowired
    private PedidoRepository pr;

    public Optional<Pedido> get(Long id) {
        return pr.findById(id);
    }

    public List<Pedido> getAll() {
        return pr.findAll();
    }

    public Pedido create(Pedido p) {
        return pr.save(p);
    }

    public void delete(Long id) {
        pr.deleteById(id);
    }
}
