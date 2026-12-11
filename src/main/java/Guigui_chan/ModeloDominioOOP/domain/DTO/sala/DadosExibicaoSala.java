package Guigui_chan.ModeloDominioOOP.domain.DTO.sala;

import Guigui_chan.ModeloDominioOOP.domain.entidades.Sala;

public record DadosExibicaoSala (String nome, String reservante, int capacidade) {
    
    private static final String LIVRE_MENSAGEM = "Ninguém (LIVRE)";
    
    public DadosExibicaoSala (String nome, int capacidade) {
        
        this(nome, LIVRE_MENSAGEM, capacidade);
    }

    public DadosExibicaoSala (String nome, String reservante) {

        this(nome, reservante, Integer.MAX_VALUE);
    }

    public DadosExibicaoSala (String nome) {

        this(nome, LIVRE_MENSAGEM, Integer.MAX_VALUE);
    }

    public DadosExibicaoSala (Sala exibida, String reservante) {

        this(exibida.getNome(), reservante, exibida.getCapacidade());
    }

    public DadosExibicaoSala (Sala exibida) {

        this(exibida.getNome(), exibida.getCapacidade());
    }
}