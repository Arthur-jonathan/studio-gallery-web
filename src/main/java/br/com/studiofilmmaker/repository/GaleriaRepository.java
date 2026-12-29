package br.com.studiofilmmaker.repository;


import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.studiofilmmaker.entity.Galeria;

public interface GaleriaRepository extends JpaRepository<Galeria, Long> {
    Optional<Galeria> findBySlug(String slug);
    List<Galeria> findByPublicaTrue();
}