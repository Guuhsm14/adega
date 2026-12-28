package br.com.gustavo.adega.controller;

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