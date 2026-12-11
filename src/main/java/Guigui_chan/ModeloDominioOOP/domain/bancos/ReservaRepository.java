package Guigui_chan.ModeloDominioOOP.domain.bancos;

import Guigui_chan.ModeloDominioOOP.domain.componentes.ReservaStatus;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Reserva;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Sala;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    Optional<Reserva> findByStatus(ReservaStatus status);

    List<Reserva> findAllByStatus(ReservaStatus status);

    Optional<Reserva> findByReservada(Sala reservada);

    Page<Reserva> findAllByInicio(LocalDate inicio, Pageable p);

    Page<Reserva> findAllByInicioAndFim(LocalDate inicio, LocalDate fim, Pageable p);
}