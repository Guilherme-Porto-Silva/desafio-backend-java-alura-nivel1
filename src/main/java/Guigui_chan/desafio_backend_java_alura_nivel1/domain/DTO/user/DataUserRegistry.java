package Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record DataUserRegistry (

        @NotBlank(message = "Nomeie o usuário que está sendo criado.") String name,

        @NotBlank(message = "Informe um e-mail para o usuário.") @Email(message = "O e-mail informado não é válido.") String email
) { }