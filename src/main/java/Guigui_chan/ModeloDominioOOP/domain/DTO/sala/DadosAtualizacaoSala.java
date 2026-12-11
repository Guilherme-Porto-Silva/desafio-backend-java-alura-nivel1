package Guigui_chan.ModeloDominioOOP.domain.DTO.sala;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoSala (

        @NotNull(message = "Qual sala será atualizada?") Long id,

        String nome, int capacidade
) { }