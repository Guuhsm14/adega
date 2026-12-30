package br.com.gustavo.adega.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

class UsuarioTest {

    @Test
    void deveAceitarSenhaCorreta() {
        var encoder = new BCryptPasswordEncoder();
        var usuario = new Usuario("Teste", "teste@exemplo.com", "123456");
        usuario.protegerSenha(encoder);

        assertTrue(usuario.senhaConfere("123456", encoder));
    }

    @Test
    void deveRecusarSenhaIncorreta() {
        var encoder = new BCryptPasswordEncoder();
        var usuario = new Usuario("Teste", "teste@exemplo.com", "123456");
        usuario.protegerSenha(encoder);

        assertFalse(usuario.senhaConfere("senhaErrada", encoder));
    }
}