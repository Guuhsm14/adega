package br.com.gustavo.adega.controller;
import java.util.List;
import br.com.gustavo.adega.model.Vinho;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import br.com.gustavo.adega.repository.VinhoRepository;
@RestController
public class VinhoController {

    private final VinhoRepository repository;

    public VinhoController(VinhoRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/vinhos")
    public List<Vinho> listarVinhos() {
        return repository.findAll();
    }

    @GetMapping("/vinhos/{id}")
    public Vinho buscarVinhos(@PathVariable int id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vinho nao encontrado"));
    }
}