package Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.room;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DataRoomUpdate(

        @NotNull(message = "Qual sala será atualizada?") Long id,

        String name,

        Integer capacity
) { }