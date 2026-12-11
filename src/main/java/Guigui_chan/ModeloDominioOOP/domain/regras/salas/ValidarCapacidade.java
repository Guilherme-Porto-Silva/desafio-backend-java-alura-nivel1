package Guigui_chan.ModeloDominioOOP.domain.regras.salas;

import Guigui_chan.ModeloDominioOOP.domain.entidades.Sala;

public class ValidarCapacidade implements ValidadorSala {

    @Override public void validar (Sala testada) {

        if (1 > testada.getCapacidade())

            throw new IllegalArgumentException("Pelo menos uma pessoa precisa caber na sala.");
    }
}