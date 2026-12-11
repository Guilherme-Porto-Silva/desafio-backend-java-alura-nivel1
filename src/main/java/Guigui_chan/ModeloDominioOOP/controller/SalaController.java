package Guigui_chan.ModeloDominioOOP.controller;

import Guigui_chan.ModeloDominioOOP.domain.DTO.sala.DadosAtualizacaoSala;
import Guigui_chan.ModeloDominioOOP.domain.DTO.sala.DadosCadastroSala;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Sala;
import Guigui_chan.ModeloDominioOOP.domain.service.SalaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping("/salas")

public class SalaController {

    private final byte TAMANHO_PAGINA_LISTAGEM = 10;

    @Autowired private SalaService servico;

    @GetMapping
    public ResponseEntity listar (@PageableDefault(size = TAMANHO_PAGINA_LISTAGEM) Pageable p) {

        Page salas = servico.listar(p);

        if (salas == null) return ResponseEntity.internalServerError().body("Houve um problema na listagem de salas...");

        return ResponseEntity.ok().body(salas);
    }

    @GetMapping("?capacidadeMinima={capacidadeMinima}")
    public ResponseEntity listar (@PathVariable int capacidadeMinima, @PageableDefault(size = TAMANHO_PAGINA_LISTAGEM) Pageable p) {

        Page salas = servico.listar(capacidadeMinima, p);

        if (salas == null) return ResponseEntity.ok().body("Não há, disponíveis agora, salas que aguentam " + capacidadeMinima + " ou mais pessoas.");

        return ResponseEntity.ok().body(salas);
    }

    @GetMapping("/inativas")
    public ResponseEntity listarInativas (@PageableDefault(size = TAMANHO_PAGINA_LISTAGEM) Pageable p) {

        Page salas = servico.listarInativas(p);

        if (salas == null) return ResponseEntity.ok().body("Todas as salas cadastradas estão ativas.");

        return ResponseEntity.ok().body(salas);
    }

    @GetMapping("?id={id}") public ResponseEntity buscar (@PathVariable Long id) {

        Sala buscada = servico.buscar(id);

        if (buscada == null) return ResponseEntity.badRequest().body("Não encontrei...");

        return ResponseEntity.ok().body(buscada);
    }

    @GetMapping("/aleatoria") public ResponseEntity buscarAleatoria () {

        Sala buscada = servico.buscar();

        if (buscada == null) return ResponseEntity.ok().body("Parece que todas as salas cadastradas estão reservadas ou inativas, agora.");

        return ResponseEntity.ok().body(buscada);
    }

    @PostMapping public ResponseEntity criar (@RequestBody @Valid DadosCadastroSala dados) {

        servico.criar(dados);

        return ResponseEntity.ok().body("Sala criada com sucesso.");
    }

    @PutMapping public ResponseEntity atualizar (@RequestBody @Valid DadosAtualizacaoSala dados) {

        servico.atualizar(dados);

        return ResponseEntity.ok().body("Sala atualizada com sucesso.");
    }

    @DeleteMapping public ResponseEntity remover (@RequestBody Long id) {

        servico.remover(id);

        return ResponseEntity.ok().body("Sala removida com sucesso.");
    }
}