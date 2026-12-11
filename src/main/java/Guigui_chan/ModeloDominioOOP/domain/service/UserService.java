package Guigui_chan.ModeloDominioOOP.domain.service;

import Guigui_chan.ModeloDominioOOP.domain.DTO.usuario.DadosAtualizacaoUsuario;
import Guigui_chan.ModeloDominioOOP.domain.DTO.usuario.DadosCadastroUsuario;
import Guigui_chan.ModeloDominioOOP.domain.bancos.UsuarioRepository;
import Guigui_chan.ModeloDominioOOP.domain.entidades.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service public class UserService {

    private final UsuarioRepository BANCO;

    public UserService(UsuarioRepository banco) { BANCO = banco; }

    public List listar () {

        return BANCO.findAll();
    }

    public Usuario buscar (Long id) {

        return BANCO.findById(id).get();
    }

    @Transactional public void criar (DadosCadastroUsuario dados) {

        BANCO.save(new Usuario(dados));
    }

    @Transactional public void atualizar (DadosAtualizacaoUsuario dados) {

        Usuario atualizado = BANCO.findById(dados.id())

          .orElseThrow(() -> new IllegalArgumentException("Não encontrei o usuário que devia ser atualizado."));
    }

    @Transactional public void remover (Long id) {

        Usuario removido = BANCO.findById(id)

          .orElseThrow(() -> new IllegalArgumentException("Não encontrei o usuário que devia ser removido. Talvez, esta operação tenha sido rodada uma segunda vez, por engano."));

        BANCO.delete(removido);
    }
}