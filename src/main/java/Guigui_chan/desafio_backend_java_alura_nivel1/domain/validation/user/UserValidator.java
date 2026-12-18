package Guigui_chan.desafio_backend_java_alura_nivel1.domain.validation.user;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity.User;
import org.springframework.stereotype.Component;

@Component public interface UserValidator {

    void validate(User tested);
}