package Guigui_chan.ModeloDominioOOP.domain.service;

import Guigui_chan.ModeloDominioOOP.domain.DTO.usuario.DadosAtualizacaoUsuario;
import Guigui_chan.ModeloDominioOOP.domain.DTO.usuario.DadosCadastroUsuario;
import Guigui_chan.ModeloDominioOOP.domain.bancos.UsuarioRepository;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Usuario;
import Guigui_chan.ModeloDominioOOP.domain.regras.usuarios.ValidadorUsuario;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service public class UserService {

    @Autowired List<ValidadorUsuario> validadores;

    private final UsuarioRepository BANCO;

    public UserService(UsuarioRepository banco) { BANCO = banco; }

    public List listar () {

        return BANCO.findAll();
    }

    public Usuario buscar (Long id) {

        return BANCO.findById(id).get();
    }

    @Transactional public void criar (DadosCadastroUsuario dados) {

        Usuario criado = new Usuario(dados);

        validadores.forEach(validador -> validador.validar(criado));

        BANCO.save(criado);
    }

    @Transactional public void atualizar (DadosAtualizacaoUsuario dados) {

        Usuario atualizado = BANCO.findById(dados.id())

          .orElseThrow(() -> new IllegalArgumentException("Não encontrei o usuário que devia ser atualizado."));

        validadores.forEach(validador -> validador.validar(atualizado));
    }

    @Transactional public void remover (Long id) {

        Usuario removido = BANCO.findById(id)

          .orElseThrow(() -> new IllegalArgumentException("Não encontrei o usuário que devia ser removido. Talvez, esta operação tenha sido rodada uma segunda vez, por engano."));

        BANCO.delete(removido);
    }
}