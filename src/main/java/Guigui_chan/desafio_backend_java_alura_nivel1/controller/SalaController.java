package Guigui_chan.desafio_backend_java_alura_nivel1.controller;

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
 * Porta de entrada HTTP das salas. Traduz requisições e deixa as decisões para o {@link SalaService}.
 *
 * <p>Cada consulta segue o mesmo desenho: pede o {@link Optional} ao serviço e escolhe a resposta com
 * {@code if (esperada.isPresent())} (retorno bom) e {@code else} (retorno ruim).</p>
 */
@RestController

@RequestMapping("/salas")

public class SalaController {

    private final byte TAMANHO_PAGINA_LISTAGEM = 10;

    private final SalaService SERVICO;

    public SalaController (SalaService servico) { SERVICO = servico; }

    /**
     * Procura uma sala pelo id.
     *
     * @param id o id da sala procurada
     * @return {@code 200 OK} com a sala, ou {@code 404 Not Found} com uma explicação quando o id é desconhecido
     */
    @GetMapping(params = "id") public ResponseEntity buscar (@RequestParam Long id) {

        Optional<DadosExibicaoSala> esperada = SERVICO.buscar(id);

        if (esperada.isPresent()) return ResponseEntity.ok().body(esperada.get());

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não encontrei a sala " + id + ".");
    }

    /**
     * Lista as salas ativas, página por página.
     *
     * @param p a página pedida
     * @return {@code 200 OK} com a página, ou {@code 404 Not Found} com uma explicação quando nenhuma sala está ativa
     */
    @GetMapping public ResponseEntity listar (@PageableDefault(size = TAMANHO_PAGINA_LISTAGEM) Pageable p) {

        Optional<Page<DadosExibicaoSala>> esperada = SERVICO.listar(p);

        if (esperada.isPresent()) return ResponseEntity.ok().body(esperada.get());

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não há salas ativas no momento.");
    }
}