package Guigui_chan.desafio_backend_java_alura_nivel1.domain.service;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.reservation.DataReservationDisplay;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.reservation.DataReservationRegistry;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.reservation.DataReservationUpdate;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.bank.ReservationBank;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.bank.RoomBank;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.bank.UserBank;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity.Reservation;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity.Room;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity.User;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.validation.reservation.ReservationValidator;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service public class ReservationService {

    @Autowired List<ReservationValidator> validators;

    private final ReservationBank BANK;

    private final RoomBank ROOMS;

    private final UserBank USERS;

    public ReservationService (ReservationBank bank, RoomBank rooms, UserBank users) {

        BANK = bank;

        ROOMS = rooms;

        USERS = users;
    }

    private final String RESERVATION_NOT_FOUND_WARN = "A reserva com a qual um trabalho foi requisitado não foi encontrada no banco de dados. Tente cadastrá-la.";

    private final String ROOM_NOT_FOUND_WARN = "A sala com a qual uma reserva foi requisitada não foi encontrada no banco de dados. Tente cadastrá-la.";

    private final String USER_NOT_FOUND_WARN = "O usuário com o qual uma reserva foi requisitada não foi encontrado no banco de dados. Tente cadastrá-lo.";

    public Optional<DataReservationDisplay> search (Long id) {

        return BANK.findById(id).map(DataReservationDisplay::new);
    }

    public Optional<Page<DataReservationDisplay>> list (Pageable p) {

        Page<DataReservationDisplay> reservations = BANK.findAllByActiveTrue(p).map(DataReservationDisplay::new);

        if (reservations.isEmpty()) return Optional.empty();

        return Optional.of(reservations);
    }

    @Transactional public void cadastre (DataReservationRegistry data) {

        Optional<User> reserverOptional = USERS.findById(data.userId());

        if (reserverOptional.isEmpty()) throw new IllegalArgumentException(USER_NOT_FOUND_WARN);

        User reserver = reserverOptional.get();

        Optional<Room> reservedOptional = ROOMS.findById(data.roomId());

        if (reservedOptional.isEmpty()) throw new IllegalArgumentException(ROOM_NOT_FOUND_WARN);

        Room reserved = reservedOptional.get();

        Reservation created = new Reservation(reserved, reserver, data.start(), data.end(), true);

        for (ReservationValidator validator: validators) validator.validate(created);

        BANK.save(created);
    }

    @Transactional public void update (DataReservationUpdate data) {

        Optional<Reservation> updatedOptional = BANK.findById(data.id());

        if (updatedOptional.isEmpty())

            throw new IllegalArgumentException(RESERVATION_NOT_FOUND_WARN);

        Reservation updated = updatedOptional.get();

        if (data.userId() != null) {

            Optional<User> reserverOptional = USERS.findById(data.userId());

            if (reserverOptional.isEmpty()) throw new IllegalArgumentException(USER_NOT_FOUND_WARN);

            updated.setReserver(reserverOptional.get());
        }

        if (data.roomId() != null) {

            Optional<Room> reservedOptional = ROOMS.findById(data.roomId());

            if (reservedOptional.isEmpty()) throw new IllegalArgumentException(ROOM_NOT_FOUND_WARN);

            updated.setReserved(reservedOptional.get());
        }

        if ( (data.start() != null && data.end() != null) && (data.end().isBerfore(data.start())) )

            System.out.println("Foi tentado definir a reserva da sala com id " + data.id()

            + " para começar em " + ata.start() + " e acabar em " + data.end() + "! Vê se pode um trem desses?!");

        else {
            if (data.start() != null) updated.setStart(data.start());

            if (data.end() != null) updated.setEnd(data.end());
        }
    }

    @Transactional public boolean delete (Long id) {

        Optional<Reservation> deletedOptional = BANK.findById(id);

        if (deletedOptional.isEmpty()) return false;

        Reservation deleted = deletedOptional.get();

        BANK.delete(deleted);

        return true;
    }

    @Transactional public boolean toggleActivity (Long id) {

        Optional<Reservation> toggledOptional = BANK.findById(id);

        if (toggledOptional.isEmpty()) return false;

        Reservation toggled = toggledOptional.get();

        toggled.setActive(!toggled.getActive());

        return true;
    }
}