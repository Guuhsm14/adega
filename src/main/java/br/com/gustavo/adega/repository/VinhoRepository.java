package br.com.gustavo.adega.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.gustavo.adega.model.Vinho;

public interface VinhoRepository extends JpaRepository<Vinho, Integer> {
}