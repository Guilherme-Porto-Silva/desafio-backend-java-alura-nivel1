package Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.room;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity.Room;

public record DataRoomDisplay (String name, int capacity) {

    public DataRoomDisplay (Room displayed) {

        this(displayed.getName(), displayed.getCapacity());
    }
}