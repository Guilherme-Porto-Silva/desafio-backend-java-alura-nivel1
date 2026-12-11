package Guigui_chan.ModeloDominioOOP.controller;

import Guigui_chan.ModeloDominioOOP.domain.DTO.reserva.DadosAtualizacaoReserva;
import Guigui_chan.ModeloDominioOOP.domain.DTO.reserva.DadosCadastroReserva;
import Guigui_chan.ModeloDominioOOP.domain.componentes.ReservaStatus;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Reserva;
import Guigui_chan.ModeloDominioOOP.domain.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController

@RequestMapping("/reservas")

public class ReservaController {

    private final byte TAMANHO_PAGINA_LISTAGEM = 10;

    @Autowired private ReservaService servico;

    @GetMapping
    public ResponseEntity listar (@PageableDefault(size = TAMANHO_PAGINA_LISTAGEM) Pageable p) {

//      Trabalhando com null aqui para evitar um lançamento de exeção.

//      Criamos uma classe a menos, assim, o que deixa o sistema mais leve.

        Page reservas = servico.listar(p);

        if (reservas == null || reservas.isEmpty()) return ResponseEntity.internalServerError().body("Houve um problema na listagem de Reservas...");

        return ResponseEntity.ok().body(reservas);
    }

    @GetMapping("?id={id}") public ResponseEntity buscar (@PathVariable Long id) {

        Reserva buscada = servico.buscar(id);

        if (buscada == null) return ResponseEntity.badRequest().body("Não encontrei...");

        return ResponseEntity.ok().body(buscada);
    }

    @GetMapping("?status={status}") public ResponseEntity buscar (@PathVariable ReservaStatus status) {

        Reserva buscada = servico.buscar(status);

        if (buscada == null) return ResponseEntity.ok().body("Não encontrei uma reserva sequer com o status " + status);

        return ResponseEntity.ok().body(buscada);
    }

    @GetMapping("?inicio={inicio}") public ResponseEntity buscar (@PathVariable LocalDate inicio, @PageableDefault(size = TAMANHO_PAGINA_LISTAGEM) Pageable p) {

        Page reservas = servico.buscar(inicio, p);

        if (reservas == null || reservas.isEmpty()) return ResponseEntity.badRequest().body("Não encontrei...");

        return ResponseEntity.ok().body(reservas);
    }

    @GetMapping("?inicio={inicio}&fim={fim}")
    public ResponseEntity buscar (@PathVariable LocalDate inicio, @PathVariable LocalDate fim, @PageableDefault(size = TAMANHO_PAGINA_LISTAGEM) Pageable p) {

        Page reservas = servico.buscar(inicio, fim, p);

        if (reservas == null || reservas.isEmpty()) return ResponseEntity.badRequest().body("Não encontrei...");

        return ResponseEntity.ok().body(reservas);
    }

    @PostMapping
    public ResponseEntity criar (@RequestBody @Valid DadosCadastroReserva dados) {

//      servico.criar(dados); chama os validadores.

//      Os validadores lançam exeções, quando a reserva criada não passa no teste.

//      Isso impossibilita que a técnica do null seja usada, tornando o @ExceptionHandler (Senior.java) a escolha mais limpa.

        servico.criar(dados);

        return ResponseEntity.ok().body("Reserva criada com sucesso.");
    }

    @PutMapping
    public ResponseEntity atualizar (@RequestBody @Valid DadosAtualizacaoReserva dados) {

        servico.atualizar(dados);

        return ResponseEntity.ok().body("Reserva atualizada com sucesso.");
    }

    @DeleteMapping public ResponseEntity remover (@RequestBody Long id) {

        servico.remover(id);

        return ResponseEntity.ok().body("Reserva removida com sucesso.");
    }
}