package br.com.gustavo.adega.controller;
import java.util.List;
import br.com.gustavo.adega.model.Vinho;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
@RestController
public class VinhoController {
    @GetMapping("/vinhos")
    public List<Vinho> listarVinhos() {
        return List.of(
                new Vinho(101, "Casillero del Diablo Cabernet Sauvignon", "Tinto", "2022", 65.90),
                new Vinho(102, "Miolo Selecao Chardonnay", "Branco", "2023", 49.90),
                new Vinho(103, "Pergola Tinto Suave", "Suave", "2024", 28.50),
                new Vinho(104, "Salton Intenso Merlot", "Tinto", "2021", 58.00),
                new Vinho(105, "Concha y Toro Reservado Sauvignon Blanc", "Branco", "2023", 42.90),
                new Vinho(106, "Country Wine Branco Suave", "Suave", "2024", 24.90));
}
    @GetMapping("/vinhos/{id}")
    public Vinho buscarVinhos(@PathVariable int id) {
        for (Vinho vinho : listarVinhos()) {
            if (vinho.getId() == id) {
                return vinho;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Vinho não encontrado");
    }
}