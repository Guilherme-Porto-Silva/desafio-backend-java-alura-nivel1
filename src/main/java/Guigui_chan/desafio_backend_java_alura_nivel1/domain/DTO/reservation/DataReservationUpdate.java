package Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.reservation;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record DataReservationUpdate (

        @NotNull(message = "Qual reserva será atualizada?") Long id,

        Long userId,

        Long roomId,

        LocalDateTime start,

        LocalDateTime end
) { }