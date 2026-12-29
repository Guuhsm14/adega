package br.com.gustavo.adega.controller;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;
import br.com.gustavo.adega.model.ItemCarrinho;
import br.com.gustavo.adega.repository.VinhoRepository;

@RestController
public class CarrinhoController {
    private final VinhoRepository repository;

    public CarrinhoController(VinhoRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/carrinho")
    public Map<Integer, Integer> adicionar(@RequestBody ItemCarrinho item, HttpSession session) {
        Map<Integer, Integer> carrinho = pegarCarrinho(session);
        if (item.quantidade() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantidade invalida");
        } else if (!repository.existsById(item.vinhoId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Vinho nao encontrado");
        }
        carrinho.put(item.vinhoId(), carrinho.getOrDefault(item.vinhoId(), 0) + item.quantidade());
        return carrinho;
    }

    @GetMapping("/carrinho")
    public Map<Integer, Integer> verCarrinho(HttpSession session) {
        return pegarCarrinho(session);
    }

    @DeleteMapping("/carrinho/{vinhoId}")
    public Map<Integer, Integer> remover(@PathVariable int vinhoId, HttpSession session) {
        if (!repository.existsById(vinhoId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Vinho nao encontrado");
        }
        Map<Integer, Integer> carrinho = pegarCarrinho(session);
        if (!carrinho.containsKey(vinhoId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Vinho nao encontrado no carrinho");
        }
        removeCarrinhoItem(carrinho, vinhoId);
        return carrinho;
    }

    private void removeCarrinhoItem(Map<Integer, Integer> carrinho, int vinhoId) {
        int quantidadeAtual = carrinho.get(vinhoId);
        if (quantidadeAtual > 1) {
            carrinho.put(vinhoId, quantidadeAtual - 1);
        } else {
            carrinho.remove(vinhoId);
        }

    }

    @GetMapping("/carrinho/total")
    public BigDecimal total(HttpSession session) {
        Map<Integer, Integer> carrinho = pegarCarrinho(session);
        BigDecimal total = BigDecimal.ZERO;

        for (var item : carrinho.entrySet()) {
            var vinho = repository.findById(item.getKey()).orElseThrow();
            BigDecimal preco = BigDecimal.valueOf(vinho.getPreco());
            BigDecimal quantidade = BigDecimal.valueOf(item.getValue());
            total = total.add(preco.multiply(quantidade));
        }

        return total;
    }

    private Map<Integer, Integer> pegarCarrinho(HttpSession session) {
        if (session.getAttribute("usuarioId") == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Faca login primeiro");
        }
        Map<Integer, Integer> carrinho = (Map<Integer, Integer>) session.getAttribute("carrinho");
        if (carrinho == null) {
            carrinho = new HashMap<>();
            session.setAttribute("carrinho", carrinho);
        }
        return carrinho;
    }

}