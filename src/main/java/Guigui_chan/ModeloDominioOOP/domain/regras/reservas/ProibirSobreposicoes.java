package Guigui_chan.ModeloDominioOOP.domain.regras.reservas;

import Guigui_chan.ModeloDominioOOP.domain.bancos.ReservaRepository;
import Guigui_chan.ModeloDominioOOP.domain.componentes.ReservaStatus;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Reserva;

import java.util.List;

public class ProibirSobreposicoes implements ValidadorReserva {

    private ReservaRepository BANCO;

    public ProibirSobreposicoes (ReservaRepository banco) { BANCO = banco; }

    @Override public void validar (Reserva testada) {

        List<Reserva> feitas = BANCO.findAllByStatus(ReservaStatus.ATIVA);
        
        for (Reserva feita: feitas)

            if (testada.getInicio().isBefore(feita.getFim()))

                throw new IllegalArgumentException("Esta sala está reservada, no momento. Ela estará livre na data " + feita.getFim());
    }
}