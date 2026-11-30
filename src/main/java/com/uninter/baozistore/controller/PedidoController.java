package com.uninter.baozistore.controller;

import java.net.URI;
import java.util.List;

import com.uninter.baozistore.model.Pedido;
import com.uninter.baozistore.repository.PedidoRepository;
import com.uninter.baozistore.repository.ClienteRepository;
import com.uninter.baozistore.repository.ProdutoRepository;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoRepository repository;
    private final ClienteRepository clientes;
    private final ProdutoRepository produtos;

    public PedidoController(PedidoRepository repository,
                            ClienteRepository clientes, ProdutoRepository produtos) {
        this.repository = repository;
        this.clientes = clientes;
        this.produtos = produtos;
    }

    @PostMapping
    public ResponseEntity<Pedido> criar(@Valid @RequestBody DadosPedido dados) {
        Pedido salvo = repository.save(preencher(new Pedido(), dados));
        return ResponseEntity.created(URI.create("/pedidos/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public List<Pedido> listar() {
        return repository.findAll(Sort.by("id"));
    }

    @GetMapping("/{id}")
    public Pedido consultar(@PathVariable Long id) {
        return buscar(id);
    }

    @PutMapping("/{id}")
    public Pedido atualizar(@PathVariable Long id, @Valid @RequestBody DadosPedido dados) {
        return repository.save(preencher(buscar(id), dados));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        repository.delete(buscar(id));
        repository.flush();
    }

    private Pedido buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado"));
    }

    private Pedido preencher(Pedido destino, DadosPedido dados) {
        destino.setCliente(clientes.findById(dados.clienteId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado")));
        destino.setProduto(produtos.findById(dados.produtoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado")));
        destino.setQuantidade(dados.quantidade());
        return destino;
    }

    public record DadosPedido(@NotNull @Positive Long clienteId,
                              @NotNull @Positive Long produtoId,
                              @NotNull @Positive Integer quantidade) {
    }
}
