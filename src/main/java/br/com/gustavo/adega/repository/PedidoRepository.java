package br.com.gustavo.adega.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import br.com.gustavo.adega.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    Optional<Pedido> findByUsuarioId(Long usuarioId);

    public Optional<Pedido> findByUsuarioIdAndStatus(Long usuarioId, String status);
}