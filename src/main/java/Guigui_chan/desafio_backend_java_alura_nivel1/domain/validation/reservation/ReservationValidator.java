package Guigui_chan.desafio_backend_java_alura_nivel1.domain.validation.reservation;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity.Reservation;

public interface ReservationValidator {

    void validate(Reservation reservation);
}