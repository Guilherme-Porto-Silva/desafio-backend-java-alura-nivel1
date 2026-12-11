package Guigui_chan.ModeloDominioOOP.domain.entidades;

import Guigui_chan.ModeloDominioOOP.domain.DTO.sala.DadosCadastroSala;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name = "salas") public class Sala {

//    Identifica a sala em relacionamentos com a reserva.

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

//    Identifica a sala na interface com os usuários (humanos (não costumam falar números)).

    private String nome;

//    Estabelece a hora de bloquear a entrada de usuários novos para evitar o colápso da sala.

    private Integer capacidade;

    private Boolean ativa;

    @OneToMany(mappedBy = "reservada") private List<Reserva> reservas;

    @Deprecated public Sala () {}

    public Sala (DadosCadastroSala dados) {

        if (dados.nome() == null || dados.nome().isBlank()) nome = "Nova Sala";
        
        else nome = dados.nome();

        if (dados.capacidade() == null) capacidade = Integer.MAX_VALUE;

        else capacidade = dados.capacidade();

        ativa = true;

        reservas = new ArrayList<>();
    }

    public void desativar () { ativa = false; }

    public void reativar () { ativa = true; }

    public void renomear (String novoNome) { nome = novoNome; }

    public void redimensionar (int novaCapacidade) { capacidade = novaCapacidade; }

    public boolean estaAtiva () { return ativa; }

    public int getCapacidade () { return capacidade; }

    public String getNome () { return nome; }

    public void setReservas (List<Reserva> novasReservas) { reservas = novasReservas; }
}