package Guigui_chan.ModeloDominioOOP.domain.entidades;

import Guigui_chan.ModeloDominioOOP.domain.DTO.usuario.DadosCadastroUsuario;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity @Table(name = "usuarios") public class Usuario {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    @OneToMany(mappedBy = "reservante") private List<Reserva> reservas;

    private String nome;

    @Deprecated public Usuario () {}

    public Usuario (DadosCadastroUsuario dados) {

        nome = dados.nome();

        reservas = new ArrayList<>();
    }

    public void setReservas (List<Reserva> novasReservas) { reservas = novasReservas; }

    public String getNome () { return nome; }

    public void setNome (String novoNome) { nome = novoNome; }
}