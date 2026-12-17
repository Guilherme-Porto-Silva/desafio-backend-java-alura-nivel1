package Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.room;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DataRoomRegistry (

        @NotBlank(message = "Nomeie a sala que estas criando agora.") String name,

        @NotNull(message = "Quantos usuários por vez caberão na sala criada agora?") Integer capacity
) { }