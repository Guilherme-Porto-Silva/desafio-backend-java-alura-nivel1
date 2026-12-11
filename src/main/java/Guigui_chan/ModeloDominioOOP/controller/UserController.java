package Guigui_chan.ModeloDominioOOP.controller;

import Guigui_chan.ModeloDominioOOP.domain.DTO.usuario.DadosAtualizacaoUsuario;
import Guigui_chan.ModeloDominioOOP.domain.DTO.usuario.DadosCadastroUsuario;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Usuario;
import Guigui_chan.ModeloDominioOOP.domain.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController

@RequestMapping("/usuarios")

public class UserController {

    @Autowired private UserService servico;

    @GetMapping public ResponseEntity listar () {

        List usuarios = servico.listar();

        if (usuarios == null) return ResponseEntity.internalServerError().body("Houve um problema na listagem de usuários...");

        return ResponseEntity.ok().body(usuarios);
    }

    @GetMapping("?id={id}") public ResponseEntity buscar (@PathVariable Long id) {

        Usuario buscado = servico.buscar(id);

        if (buscado == null) return ResponseEntity.badRequest().body("Não encontrei...");

        return ResponseEntity.ok().body(buscado);
    }

    @PostMapping
    public ResponseEntity criar (@RequestBody @Valid DadosCadastroUsuario dados) {

        servico.criar(dados);

        return ResponseEntity.ok().body("Usuário criado com sucesso.");
    }

    @PutMapping
    public ResponseEntity atualizar (@RequestBody @Valid DadosAtualizacaoUsuario dados) {

        servico.atualizar(dados);

        return ResponseEntity.ok().body("Usuário atualizado com sucesso.");
    }

    @DeleteMapping public ResponseEntity remover (@RequestBody Long id) {

        servico.remover(id);

        return ResponseEntity.ok().body("Usuário removido com sucesso.");
    }
}