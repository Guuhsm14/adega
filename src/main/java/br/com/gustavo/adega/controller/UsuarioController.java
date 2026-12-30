package br.com.gustavo.adega.controller;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.com.gustavo.adega.model.LoginRequest;
import br.com.gustavo.adega.model.Usuario;
import br.com.gustavo.adega.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;

@RestController
public class UsuarioController {
    private UsuarioRepository repository;

    private final PasswordEncoder encoder = new BCryptPasswordEncoder();

    public UsuarioController(UsuarioRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/usuarios")
    public Usuario cadastrar(@RequestBody Usuario usuario) {
        if (repository.findByEmail(usuario.getEmail()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail ja cadastrado");
        }
        usuario.protegerSenha(encoder);
        return repository.save(usuario);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request, HttpSession session) {
        var usuario = repository.findByEmail(request.email())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "E-mail ou senha invalidos"));
        if (usuario.senhaConfere(request.senha(), encoder)) {
            session.setAttribute("usuarioId", usuario.getId());
            return "Login realizado com sucesso!";
        } else {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "E-mail ou senha invalidos");
        }
    }

    @GetMapping("/sessao")
    public String verificarSessao(HttpSession session) {
        Long usuarioId = (Long) session.getAttribute("usuarioId");
        if (usuarioId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Faca login primeiro");
        }
        return "Usuario logado: " + usuarioId;
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "Logout realizado com sucesso!";
    }
}