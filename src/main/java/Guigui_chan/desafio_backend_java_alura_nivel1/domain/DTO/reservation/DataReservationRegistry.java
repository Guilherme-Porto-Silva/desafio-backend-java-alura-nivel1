package Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.reservation;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record DataReservationRegistry (

        @NotNull(message = "Qual usuário fará a reserva?") Long userId,

        @NotNull(message = "Qual sala será reservada?") Long roomId,

        @NotNull(message = "Informe o início da reserva.") LocalDateTime start,

        @NotNull(message = "Informe o fim da reserva.") LocalDateTime end
) { }