package Guigui_chan.desafio_backend_java_alura_nivel1.domain.bank;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository public interface RoomBank extends JpaRepository<Room, Long> {

    Page<Room> findAllByActiveTrue(Pageable p);
}