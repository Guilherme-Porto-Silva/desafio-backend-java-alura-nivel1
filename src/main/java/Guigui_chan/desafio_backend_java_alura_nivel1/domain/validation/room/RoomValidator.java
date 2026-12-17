package Guigui_chan.desafio_backend_java_alura_nivel1.domain.validation.room;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity.Room;
import org.springframework.stereotype.Component;

@Component public interface RoomValidator {

    public void validate(Room tested);
}