package Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.reservation;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity.Reservation;
import java.time.LocalDateTime;

public record DataReservationDisplay (Long userId, Long roomId, LocalDateTime start, LocalDateTime end, Boolean active) {

    public DataReservationDisplay (Reservation displayed) {

        this(displayed.getReserver().getId(), displayed.getReserved().getId(), displayed.getStart(), displayed.getEnd(), displayed.getActive());
    }
}