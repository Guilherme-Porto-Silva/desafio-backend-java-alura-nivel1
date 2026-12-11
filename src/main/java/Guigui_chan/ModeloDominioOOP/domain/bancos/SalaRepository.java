package Guigui_chan.ModeloDominioOOP.domain.bancos;

import Guigui_chan.ModeloDominioOOP.domain.entidades.Sala;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface SalaRepository extends JpaRepository<Sala, Long> {

    Optional<Sala> findByAtivaTrue();

    Page<Sala> findAllByAtivaTrue(Pageable p);

    Page<Sala> findAllByAtivaFalse(Pageable p);

    Page<Sala> findAllByCapacidadeIsGreaterThanAndAtivaTrue(int capacidade, Pageable p);
}