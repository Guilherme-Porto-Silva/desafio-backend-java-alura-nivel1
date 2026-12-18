package Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.user;

import jakarta.validation.constraints.NotNull;

public record DataUserUpdate (

        @NotNull(message = "Qual usuário será atualizado?") Long id,

        String name,

        String email
) { }