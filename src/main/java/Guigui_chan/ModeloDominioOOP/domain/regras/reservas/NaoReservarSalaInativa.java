package Guigui_chan.ModeloDominioOOP.domain.regras.reservas;

import Guigui_chan.ModeloDominioOOP.domain.entidades.Sala;
import Guigui_chan.ModeloDominioOOP.domain.regras.salas.ValidadorSala;

public class NaoReservarSalaInativa implements ValidadorSala {

    @Override public void validar (Sala testada) {

        if (testada.estaAtiva()) return;

        throw new IllegalArgumentException("A sala \"" + testada.getNome() + "\" foi desativada.");
    }
}