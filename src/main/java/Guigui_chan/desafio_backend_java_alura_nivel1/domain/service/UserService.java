package Guigui_chan.desafio_backend_java_alura_nivel1.domain.service;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.user.DataUserDisplay;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.user.DataUserRegistry;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.user.DataUserUpdate;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.bank.UserBank;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity.User;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.validation.user.UserValidator;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service public class UserService {

    @Autowired List<UserValidator> validators;

    private final UserBank BANK;

    public UserService (UserBank bank) { BANK = bank; }

    private final String USER_NOT_FOUND_WARN = "O usuário com o qual um trabalho foi requisitado não foi encontrado no banco de dados. Tente cadastrá-lo.";

    public Optional<DataUserDisplay> search (Long id) {

        return BANK.findById(id).map(DataUserDisplay::new);
    }

    public Optional<Page<DataUserDisplay>> list (Pageable p) {

        Page<DataUserDisplay> users = BANK.findAllByActiveTrue(p).map(DataUserDisplay::new);

        if (users.isEmpty()) return Optional.empty();

        return Optional.of(users);
    }

    @Transactional public void cadastre (DataUserRegistry data) {

        User created = new User(data);

        for (UserValidator validator: validators) validator.validate(created);

        BANK.save(created);
    }

    @Transactional public void update (DataUserUpdate data) {

        Optional<User> updatedOptional = BANK.findById(data.id());

        if (updatedOptional.isEmpty())

            throw new IllegalArgumentException(USER_NOT_FOUND_WARN);

        User updated = updatedOptional.get();

        if (data.name() != null && data.name().trim().length() > 2) updated.setName(data.name().trim());

        if (data.email() != null && !data.email().isBlank()) updated.setEmail(data.email().trim());
    }

    @Transactional public boolean delete (Long id) {

        Optional<User> deletedOptional = BANK.findById(id);

        if (deletedOptional.isEmpty()) return false;

        User deleted = deletedOptional.get();

        BANK.delete(deleted);

        return true;
    }

    @Transactional public boolean toggleActivity (Long id) {

        Optional<User> toggledOptional = BANK.findById(id);

        if (toggledOptional.isEmpty()) return false;

        User toggled = toggledOptional.get();

        toggled.setActive(!toggled.getActive());

        return true;
    }
}