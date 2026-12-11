package Guigui_chan.ModeloDominioOOP.domain.service;

import Guigui_chan.ModeloDominioOOP.domain.DTO.sala.DadosAtualizacaoSala;
import Guigui_chan.ModeloDominioOOP.domain.DTO.sala.DadosCadastroSala;
import Guigui_chan.ModeloDominioOOP.domain.DTO.sala.DadosExibicaoSala;
import Guigui_chan.ModeloDominioOOP.domain.bancos.SalaRepository;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Sala;
import Guigui_chan.ModeloDominioOOP.domain.regras.salas.ValidadorSala;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service public class SalaService {

    @Autowired List<ValidadorSala> validadores;
    
    private final SalaRepository BANCO;

    public SalaService (SalaRepository banco) { BANCO = banco; }

    public Page<DadosExibicaoSala> listar (Pageable p) {
        
        return BANCO.findAllByAtivaTrue(p).map(DadosExibicaoSala::new);
    }

    public Page<DadosExibicaoSala> listar (int capacidadeMinima, Pageable p) {

        return BANCO.findAllByCapacidadeIsGreaterThanAndAtivaTrue(capacidadeMinima, p).map(DadosExibicaoSala::new);
    }

    public Page<DadosExibicaoSala> listarInativas (Pageable p) {

        return BANCO.findAllByAtivaFalse(p).map(DadosExibicaoSala::new);
    }

    public Sala buscar (Long id) {
        
        return BANCO.findById(id).get();
    }

    public Sala buscar () {

        return BANCO.findByAtivaTrue().get();
    }

    @Transactional public void criar (DadosCadastroSala dados) {

        Sala criada = new Sala(dados);

        validadores.forEach((validador) -> validador.validar(criada));

        BANCO.save(criada);
    }

    @Transactional public void remover (Long id) {

        Sala removida = BANCO.findById(id)

          .orElseThrow(() -> new IllegalArgumentException("Não achei a sala que devia ser removida. Talvez, esta operação tenha sido rodada duas vezes, por engano."));

        BANCO.delete(removida);
    }

    @Transactional public void atualizar (DadosAtualizacaoSala dados) {

        Sala atualizada = BANCO.findById(dados.id())

          .orElseThrow(() -> new IllegalArgumentException("Não achei a sala que devia ser atualizada."));

        if (!dados.nome().trim().isEmpty()) atualizada.renomear(dados.nome().trim());

        if (dados.capacidade() > 0) atualizada.redimensionar(dados.capacidade());

        validadores.forEach((validador) -> validador.validar(atualizada));
    }
}