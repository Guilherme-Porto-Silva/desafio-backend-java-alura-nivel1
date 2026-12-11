package Guigui_chan.ModeloDominioOOP.domain.entidades;

import Guigui_chan.ModeloDominioOOP.domain.DTO.reserva.DadosCadastroReserva;
import Guigui_chan.ModeloDominioOOP.domain.componentes.ReservaStatus;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name = "reservas") public class Reserva {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

//  Usuario ↔ Reserva (1 para N)

//  Um Usuario pode fazer quantas Reservas requisitar → Em Usuario: @OneToMany

//  Uma Reserva só pode ser feita por um Usuario → Em Reserva: @ManyToOne

    @ManyToOne private Usuario reservante;

//  Sala ↔ Reserva (Aqui há uma pegadinha clássica de modelagem!)

//  Uma Reserva só pode conter uma Sala → Reserva aponta para 1 Sala.

//  Uma Sala só pode estar em uma Reserva de cada vez → A forma de mapear isso depende de como você armazena o histórico no banco:

//  Se o banco só guarda a reserva ativa no momento (ao finalizar, apaga ou desvincula a reserva da sala),

//  então, no banco 1 Sala só se liga a no máximo 1 Reserva. O mapeamento é @OneToOne.

//  Se você agenda horários diferentes (ex: Sala 101 reservada hoje às 14h e amanhã às 10h),

//  uma Sala terá várias Reservas no banco ao longo do tempo — ela só não pode ter duas reservas no mesmo horário.

//  Nesse caso, o mapeamento é @ManyToOne (em Reserva) e @OneToMany (em Sala), e a regra "uma de cada vez" é validada na regra de

//  negócio (Service/Banco).

//  Como o segundo caso é mais comum, deixarei assim, ao menos por enquanto.

    @ManyToOne private Sala reservada;

    private LocalDate inicio, fim;

    @Enumerated(EnumType.STRING) private ReservaStatus status;

    @Deprecated public Reserva () {}

//  Só é possível cadastrar uma reserva a partir de um DTO, pois o record tem validações do Bean Validation.

//  Essa separação de trabalhos aumenta a escalabilidade e a legibilidade do código.

    public Reserva (DadosCadastroReserva dados) {

        reservante = dados.reservante();

        reservada = dados.reservada();

//      Alguns comportamentos padrões utilizados quando o usuário não define tudo.

//      Eles impedem que o usuário tenha que decidir tudo sempre, melhorando sua experiência.

        if (dados.inicio() == null) inicio = LocalDate.now();

        else inicio = dados.inicio();

        if (dados.fim() == null) fim = LocalDate.now().plusDays(1);

        else fim = dados.fim();

        status = ReservaStatus.ATIVA;
    }

    public LocalDate getInicio () { return inicio; }

    public LocalDate getFim () { return fim; }

    public void cancelar () { status = ReservaStatus.CANCELADA; }

    public void reativar () { status = ReservaStatus.ATIVA; }

    public void setReservante (Usuario novoReservante) { reservante = novoReservante; }

    public void setReservada (Sala novaReservada) { reservada = novaReservada; }

    public void setStatus (ReservaStatus novoStatus) { status = novoStatus; }

    public void setInicio (LocalDate novoInicio) { inicio = novoInicio; }

    public void setFim (LocalDate novoFim) { fim = novoFim; }

    public ReservaStatus getStatus () { return status; }

    public Usuario getReservante () { return reservante; }

    public Sala getReservada () { return reservada; }
}