package Guigui_chan.ModeloDominioOOP.domain.service;

import Guigui_chan.ModeloDominioOOP.domain.DTO.reserva.DadosAtualizacaoReserva;
import Guigui_chan.ModeloDominioOOP.domain.DTO.reserva.DadosCadastroReserva;
import Guigui_chan.ModeloDominioOOP.domain.DTO.reserva.DadosExibicaoReserva;
import Guigui_chan.ModeloDominioOOP.domain.bancos.ReservaRepository;
import Guigui_chan.ModeloDominioOOP.domain.componentes.ReservaStatus;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Reserva;
import Guigui_chan.ModeloDominioOOP.domain.regras.reservas.ValidadorReserva;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service public class ReservaService {

    @Autowired List<ValidadorReserva> validadores;

    private final ReservaRepository BANCO;

    public ReservaService (ReservaRepository banco) { BANCO = banco; }

    public Page<DadosExibicaoReserva> listar (Pageable p) {

        return BANCO.findAll(p).map(DadosExibicaoReserva::new);
    }

    public Reserva buscar (Long id) {

//      retorna null quando o id não existe, ativando a condição da ResponseEntity.badRequest

        return BANCO.findById(id).get();
    }

    public Reserva buscar (ReservaStatus status) {

        return BANCO.findByStatus(status).get();
    }

    public Page<DadosExibicaoReserva> buscar (LocalDate inicio, Pageable p) {

        return BANCO.findAllByInicio(inicio, p).map(DadosExibicaoReserva::new);
    }

    public Page<DadosExibicaoReserva> buscar (LocalDate inicio, LocalDate fim, Pageable p) {

        return BANCO.findAllByInicioAndFim(inicio, fim, p).map(DadosExibicaoReserva::new);
    }

    @Transactional// desfaz a criação inteira, se algum validador lançar exceção
    public void criar (DadosCadastroReserva dados) {

        Reserva criada = new Reserva(dados);

        validadores.forEach((validador) -> validador.validar(criada));

        BANCO.save(criada);
    }

    @Transactional// busca e a remoção acontecem na mesma transação, evitando que a entidade fique desconectada entre uma linha e outra
    public void remover (Long id) {

        Reserva removida = BANCO.findById(id)

          .orElseThrow(() -> new IllegalArgumentException("Não achei a reserva que devia ser removida. Talvez, esta operação tenha sido rodada duas vezes, por engano."));

        BANCO.delete(removida);
    }

    @Transactional// desfaz todas as atualizações, se algum validador lançar exceção
    public void atualizar (DadosAtualizacaoReserva dados) {

        Reserva atualizada = BANCO.findById(dados.id())

          .orElseThrow(() -> new IllegalArgumentException("Não achei a reserva que devia ser atualizada."));

        if (dados.reservante() != null) atualizada.setReservante(dados.reservante());

        if (dados.reservada() != null) atualizada.setReservada(dados.reservada());

        if (dados.status() > 0) atualizada.setStatus(ReservaStatus.parseReservaStatus(dados.status()));

        validadores.forEach((validador) -> validador.validar(atualizada));
    }
}