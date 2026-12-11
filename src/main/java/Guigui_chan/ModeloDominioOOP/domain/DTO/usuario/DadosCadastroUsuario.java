package Guigui_chan.ModeloDominioOOP.domain.DTO.usuario;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroUsuario (

        @NotBlank(message = "Como devemos chamar este usuário?") String nome
) {}