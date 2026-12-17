package Guigui_chan.desafio_backend_java_alura_nivel1.domain.service;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.room.DataRoomDisplay;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.bank.RoomBank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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

    private final RoomBank BANK;

    public RoomService (RoomBank bank) { BANK = bank; }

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
}