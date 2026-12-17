package Guigui_chan.desafio_backend_java_alura_nivel1.controller;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.room.DataRoomDisplay;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.room.DataRoomRegistry;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.room.DataRoomUpdate;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
     * Procura uma sala pelo id.
     *
     * @param id o id da sala procurada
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

    /**
     * Tenta cadastrar uma nova sala no sistema, chamando o método do serviço.
     *
     * @param data o corpo da requisição HTTPS, contendo os dados que serão usados no cadastro
     * @return {@code 200 OK} com um texto dizendo que deu tudo certo, {@code 400 Bad Request} com uma explicação quando os dados eram inválidos, ou {@code 500 Internal Server Error} com uma explicação quando ocorre um problema inesperado
     */
    @PostMapping public ResponseEntity cadastre (@RequestBody @Valid DataRoomRegistry data) {

        try {

            SERVICE.cadastre(data);

            return ResponseEntity.ok().body(data.name() + " foi cadastrada com sucesso.");
        }

        catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(e);
        }

        catch (Exception e) {

            return ResponseEntity.internalServerError().body(e);
        }
    }

    /**
     * Tenta atualizar uma sala, chamando o método do serviço.
     *
     * @param data o corpo da requisição HTTPS, contendo os dados que serão usados na atualização
     * @return {@code 200 OK} com um texto dizendo que deu tudo certo, {@code 400 Bad Request} com uma explicação quando os dados eram inválidos, ou {@code 500 Internal Server Error} com uma explicação quando ocorre um problema inesperado
     */
    @PutMapping public ResponseEntity update (@RequestBody @Valid DataRoomUpdate data) {

        try {

            SERVICE.update(data);

            if (data.name().isBlank()) return ResponseEntity.ok().body("Sala atualizada com sucesso.");

            else return ResponseEntity.ok().body(data.name() + " foi atualizada com sucesso.");
        }

        catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(e);
        }

        catch (Exception e) {

            return ResponseEntity.internalServerError().body(e);
        }
    }

    /**
     * Procura uma Room pelo id e apaga ela do banco de dados.
     *
     * @param id o id da sala procurada
     * @return {@code 200 OK} com a Room, ou {@code 404 Not Found} com uma explicação quando o id é desconhecido
     */
    @DeleteMapping(params = "id") public ResponseEntity delete (@RequestParam Long id) {

        boolean worked = SERVICE.delete(id);

        if (worked) return ResponseEntity.ok().body("Sala apagada com sucesso.");

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não encontrei a sala " + id + '.');
    }

    /**
     * Tenta mudar a atividade de uma sala, chamando o método do serviço.
     *
     * @param id o id da sala procurada
     * @return {@code 200 OK} com um texto dizendo que deu tudo certo, ou {@code 404 Not Found} com uma explicação, quando a sala não é encontrada
     */
    @PutMapping(params = "id") public ResponseEntity toggleActivity (@RequestParam Long id) {

        boolean worked = SERVICE.toggleActivity(id);

        if (worked) return ResponseEntity.ok().body("Estado de atividade da sala " + id + " alterado com sucesso.");

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não encontrei a sala " + id + '.');
    }
}