package Guigui_chan.ModeloDominioOOP.domain.DTO.usuario;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoUsuario (

        @NotNull(message = "Qual usuário será atualizado?") Long id

) { }