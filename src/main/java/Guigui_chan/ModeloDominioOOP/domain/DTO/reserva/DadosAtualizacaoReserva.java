package Guigui_chan.ModeloDominioOOP.domain.DTO.reserva;

import Guigui_chan.ModeloDominioOOP.domain.entidades.Sala;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Usuario;
import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoReserva (

        @NotNull(message = "Qual reserva será atualizada?") Long id,

        Usuario reservante, Sala reservada, byte status

//        Quando o usuário não quer atualizar o status da reserva,

//        o frontend envia 0 (ou um número ainda menor) no byte status
) { }