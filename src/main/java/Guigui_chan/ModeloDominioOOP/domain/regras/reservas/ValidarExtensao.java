package Guigui_chan.ModeloDominioOOP.domain.regras.reservas;

import Guigui_chan.ModeloDominioOOP.domain.entidades.Reserva;

public class ValidarExtensao implements ValidadorReserva {

    @Override public void validar (Reserva testada) {

        if (testada.getInicio().isBefore(testada.getFim()))

            throw new IllegalArgumentException("Nenhuma sala pode acabar antes de começar.");
    }
}