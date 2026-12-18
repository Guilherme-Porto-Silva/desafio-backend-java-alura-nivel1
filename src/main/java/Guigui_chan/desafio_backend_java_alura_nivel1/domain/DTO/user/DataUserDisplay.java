package Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.user;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity.User;

public record DataUserDisplay (String name, String email, Boolean active) {

    public DataUserDisplay (User displayed) {

        this(displayed.getName(), displayed.getEmail(), displayed.getActive());
    }
}