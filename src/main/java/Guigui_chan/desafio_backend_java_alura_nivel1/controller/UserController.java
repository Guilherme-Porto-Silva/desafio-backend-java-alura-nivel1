package Guigui_chan.desafio_backend_java_alura_nivel1.controller;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.user.DataUserDisplay;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.user.DataUserRegistry;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.user.DataUserUpdate;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.service.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController

@RequestMapping("/usuarios")

public class UserController {

    private final byte LISTING_PAGE_SIZE = 10;

    private final UserService SERVICE;

    public UserController (UserService service) { SERVICE = service; }

    @GetMapping(params = "id") public ResponseEntity search (@RequestParam Long id) {

        Optional<DataUserDisplay> expected = SERVICE.search(id);

        if (expected.isPresent()) return ResponseEntity.ok().body(expected.get());

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não encontrei o usuário " + id + '.');
    }

    @GetMapping public ResponseEntity list (@PageableDefault(size = LISTING_PAGE_SIZE) Pageable p) {

        Optional<Page<DataUserDisplay>> expected = SERVICE.list(p);

        if (expected.isPresent()) return ResponseEntity.ok().body(expected.get());

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não há usuários ativos no momento.");
    }

    @PostMapping public ResponseEntity cadastre (@RequestBody @Valid DataUserRegistry data) {

        try {

            SERVICE.cadastre(data);

            return ResponseEntity.ok().body(data.name() + " foi cadastrado com sucesso.");
        }

        catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(e);
        }

        catch (Exception e) {

            return ResponseEntity.internalServerError().body(e);
        }
    }

    @PutMapping public ResponseEntity update (@RequestBody @Valid DataUserUpdate data) {

        try {

            SERVICE.update(data);

            if (data.name() == null || data.name().isBlank()) return ResponseEntity.ok().body("Usuário atualizado com sucesso.");

            else return ResponseEntity.ok().body(data.name() + " foi atualizado(a) com sucesso.");
        }

        catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(e);
        }

        catch (Exception e) {

            return ResponseEntity.internalServerError().body(e);
        }
    }

    @DeleteMapping(params = "id") public ResponseEntity delete (@RequestParam Long id) {

        boolean worked = SERVICE.delete(id);

        if (worked) return ResponseEntity.ok().body("Usuário apagado com sucesso.");

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não encontrei o usuário " + id + '.');
    }

    @PutMapping(params = "id") public ResponseEntity toggleActivity (@RequestParam Long id) {

        boolean worked = SERVICE.toggleActivity(id);

        if (worked) return ResponseEntity.ok().body("Estado de atividade do usuário " + id + " alterado com sucesso.");

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não encontrei o usuário " + id + '.');
    }
}