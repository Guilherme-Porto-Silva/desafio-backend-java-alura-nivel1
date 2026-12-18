package Guigui_chan.desafio_backend_java_alura_nivel1.controller;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.reservation.DataReservationDisplay;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.reservation.DataReservationRegistry;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.reservation.DataReservationUpdate;
import Guigui_chan.desafio_backend_java_alura_nivel1.domain.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController

@RequestMapping("/reservas")

public class ReservationController {

    private final byte LISTING_PAGE_SIZE = 10;

    private final ReservationService SERVICE;

    public ReservationController (ReservationService service) { SERVICE = service; }

    @GetMapping(params = "id") public ResponseEntity search (@RequestParam Long id) {

        Optional<DataReservationDisplay> expected = SERVICE.search(id);

        if (expected.isPresent()) return ResponseEntity.ok().body(expected.get());

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não encontrei a reserva " + id + '.');
    }

    @GetMapping public ResponseEntity list (@PageableDefault(size = LISTING_PAGE_SIZE) Pageable p) {

        Optional<Page<DataReservationDisplay>> expected = SERVICE.list(p);

        if (expected.isPresent()) return ResponseEntity.ok().body(expected.get());

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não há reservas ativas no momento.");
    }

    @PostMapping public ResponseEntity cadastre (@RequestBody @Valid DataReservationRegistry data) {

        try {

            SERVICE.cadastre(data);

            return ResponseEntity.ok().body("Reserva cadastrada com sucesso.");
        }

        catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(e);
        }

        catch (Exception e) {

            return ResponseEntity.internalServerError().body(e);
        }
    }

    @PutMapping public ResponseEntity update (@RequestBody @Valid DataReservationUpdate data) {

        try {

            SERVICE.update(data);

            return ResponseEntity.ok().body("Reserva atualizada com sucesso.");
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

        if (worked) return ResponseEntity.ok().body("Reserva apagada com sucesso.");

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não encontrei a reserva " + id + '.');
    }

    @PutMapping(params = "id") public ResponseEntity toggleActivity (@RequestParam Long id) {

        boolean worked = SERVICE.toggleActivity(id);

        if (worked) return ResponseEntity.ok().body("Estado de atividade da reserva " + id + " alterado com sucesso.");

        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não encontrei a reserva " + id + '.');
    }
}