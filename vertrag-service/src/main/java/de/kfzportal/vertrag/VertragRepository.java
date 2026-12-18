package de.kfzportal.vertrag;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface VertragRepository extends JpaRepository<Vertrag, Long> {

    Optional<Vertrag> findByVertragsnummer(String vertragsnummer);
}