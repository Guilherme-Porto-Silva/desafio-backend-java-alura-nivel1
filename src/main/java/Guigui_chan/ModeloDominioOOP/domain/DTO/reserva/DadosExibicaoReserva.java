package Guigui_chan.ModeloDominioOOP.domain.DTO.reserva;

import Guigui_chan.ModeloDominioOOP.domain.entidades.Reserva;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Sala;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Usuario;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public record DadosExibicaoReserva (String reservante, String reservada, String inicio, String fim) {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public DadosExibicaoReserva (Usuario reservante, Sala reservada, LocalDate inicio, LocalDate fim) {

        this(reservante.getNome(), reservada.getNome(), inicio.format(FORMATO), fim.format(FORMATO));
    }

    public DadosExibicaoReserva (Reserva exibida) {

        this(exibida.getReservante(), exibida.getReservada(), exibida.getInicio(), exibida.getFim());
    }
}