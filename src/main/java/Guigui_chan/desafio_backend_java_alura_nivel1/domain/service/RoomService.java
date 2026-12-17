package Guigui_chan.desafio_backend_java_alura_nivel1.domain.service;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.room.DataRoomDisplay;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.room.DataRoomRegistry;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.room.DataRoomUpdate;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.bank.RoomBank;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity.Room;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.validation.room.RoomValidator;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * Consulta as salas do sistema.
 *
 * <p>Toda consulta devolve um {@link Optional}. {@code Optional.empty()} significa "nada para mostrar"
 * (id desconhecido ou lista vazia) e ocupa o lugar do {@code null} e da exceção.</p>
 *
 * <p>Este serviço entrega o {@code Optional} pronto. Quem chama {@code get()}, depois de
 * {@code isPresent()}, é o {@code SalaController}.</p>
 */
@Service public class RoomService {

    @Autowired List<RoomValidator> validators;

    private final RoomBank BANK;

    public RoomService (RoomBank bank) { BANK = bank; }

    private final String UPDATE_ROOM_NOT_FOUND_WARN = "A sala com a qual um trabalho foi requisitado não foi encontrada no banco de daods. Tente cadastrá-la.";

    /**
     * Procura uma sala pelo id.
     *
     * @param id o id da sala procurada
     * @return a sala pronta para exibição, ou {@code Optional.empty()} quando o id é desconhecido
     */
    public Optional<DataRoomDisplay> search (Long id) {

        return BANK.findById(id).map(DataRoomDisplay::new);
    }

    /**
     * Lista as salas ativas, página por página.
     *
     * @param p a página pedida
     * @return a página de salas, ou {@code Optional.empty()} quando nenhuma sala está ativa
     */
    public Optional<Page<DataRoomDisplay>> list (Pageable p) {

        Page<DataRoomDisplay> rooms = BANK.findAllByActiveTrue(p).map(DataRoomDisplay::new);

        if (rooms.isEmpty()) return Optional.empty();

        return Optional.of(rooms);
    }

    /**
     * Cria uma sala, chamada todos os validadores para testá-la e, se nenhum validador lançar uma excessão, guarda-a no banco de dados.
     *
     * @param data os dados de cadatro vindos do controlador
     *
     */
    @Transactional public void cadastre (DataRoomRegistry data) {

        Room created = new Room(data);

        for (RoomValidator validator: validators) validator.validate(created);

        BANK.save(created);
    }

    /**
     * Atualiza uma sala, se nenhum validador lançar uma excessão.
     *
     * @param data os dados de cadatro vindos do controlador
     *
     */
    @Transactional public void update (DataRoomUpdate data) {

        Optional<Room> updatedOptional = BANK.findById(data.id());

        if (updatedOptional.isEmpty())

            throw new IllegalArgumentException(UPDATE_ROOM_NOT_FOUND_WARN);

        Room updated = updatedOptional.get();

        if (data.name() != null && data.name().trim().length() > 2) updated.setName(data.name().trim());

        if (data.capacity() != null && data.capacity() > 0) updated.setCapacity(data.capacity());
    }

    /**
     * Apaga uma sala, se o id passado existir.
     *
     * @param id o identificador da sala, vindo do controlador
     *
     * @return {@code true} quando consegue apagar a sala e {@code false} quando não consegue
     *
     */
    @Transactional public boolean delete (Long id) {

        Optional<Room> deletedOptional = BANK.findById(id);

        if (deletedOptional.isEmpty()) return false;

        Room deleted = deletedOptional.get();

        BANK.delete(deleted);

        return true;
    }

    /**
     * Muda a atividade de uma sala, se o id passado existir.
     *
     * @param id o identificador da sala, vindo do controlador
     *
     * @return {@code true} quando consegue apagar a sala e {@code false} quando não consegue
     *
     */
    @Transactional public boolean toggleActivity (Long id) {

        Optional<Room> toggledOptional = BANK.findById(id);

        if (toggledOptional.isEmpty()) return false;

        Room toggled = toggledOptional.get();

        toggled.setActive(!toggled.getActive());

        return true;
    }
}