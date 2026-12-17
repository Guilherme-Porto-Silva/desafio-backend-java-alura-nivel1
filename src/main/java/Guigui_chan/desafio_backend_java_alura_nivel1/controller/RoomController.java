package Guigui_chan.desafio_backend_java_alura_nivel1.controller;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.room.DataRoomDisplay;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.service.RoomService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Optional;

/**
 * Porta de entrada HTTP das Rooms. Traduz requisições e deixa as decisões para o {@link RoomService}.
 *
 * <p>Cada consulta segue o mesmo desenho: pede o {@link Optional} ao serviço e escolhe a resposta com
 * {@code if (expected.isPresent())} (retorno bom) e {@code else} (retorno ruim).</p>
 */
@RestController

@RequestMapping("/salas")

public class RoomController {

    private final byte LISTING_PAGE_SIZE = 10;

    private final RoomService SERVICE;

    public RoomController (RoomService service) { SERVICE = service; }

    /**
     * Procura uma Room pelo id.
     *
     * @param id o id da Room procurada
     * @return {@code 200 OK} com a Room, ou {@code 404 Not Found} com uma explicação quando o id é desconhecido
     */
    @GetMapping(params = "id") public ResponseEntity search (@RequestParam Long id) {

        Optional<DataRoomDisplay> expected = SERVICE.search(id);

        if (expected.isPresent()) return ResponseEntity.ok().body(expected.get());

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não encontrei a sala " + id + '.');
    }

    /**
     * Lista as salas ativas, página por página.
     *
     * @param p a página pedida
     * @return {@code 200 OK} com a página, ou {@code 404 Not Found} com uma explicação quando nenhuma sala está ativa
     */
    @GetMapping public ResponseEntity list (@PageableDefault(size = LISTING_PAGE_SIZE) Pageable p) {

        Optional<Page<DataRoomDisplay>> expected = SERVICE.list(p);

        if (expected.isPresent()) return ResponseEntity.ok().body(expected.get());

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não há salas ativas no momento.");
    }
}