package Guigui_chan.ModeloDominioOOP.domain.regras.usuarios;

import Guigui_chan.ModeloDominioOOP.domain.entidades.Usuario;
import java.util.ArrayList;
import java.util.List;

public class ValidarNomeUsuario implements ValidadorUsuario {

    private static final String NOME_CURTO_MENSAGEM = "O nome de um usuário precisa ter, pelo menos, 3 letras.";

    private static final String NOME_FEIO_MENSAGEM = "Crie um nome de usuário respeitoso.";

    private static final List<String> NOMES_FEIOS = new ArrayList<>(List.of("boceta","caralho","cu","merda","puta","bicha","cuzao","fdp", "otario", "babaca", "imbecil", "idiota", "cretino", "escroto", "bosta", "arrombado", "corno", "safado", "vagabundo", "piranha", "vadia", "cuzinho", "buceta", "pau", "pinto", "rola", "pica"));

    @Override public void validar (Usuario testado) {

        String nome = testado.getNome();

        if (nome.length() < 3) throw new IllegalArgumentException(NOME_CURTO_MENSAGEM);

        if (NOMES_FEIOS.contains(nome.toLowerCase())) throw new IllegalArgumentException(NOME_FEIO_MENSAGEM);
    }
}