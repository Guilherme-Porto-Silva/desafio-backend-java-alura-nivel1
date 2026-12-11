package Guigui_chan.ModeloDominioOOP.domain.DTO.reserva;

import Guigui_chan.ModeloDominioOOP.domain.entidades.Sala;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Usuario;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record DadosCadastroReserva (

        @NotNull(message = "Quem reservou a sala?") Usuario reservante,

        @NotNull(message = "Qual sala foi reservada?") Sala reservada,

        LocalDate inicio,

        LocalDate fim
) {}