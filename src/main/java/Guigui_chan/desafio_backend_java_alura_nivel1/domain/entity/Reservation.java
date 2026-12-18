package Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity

@Table(name = "reservas")

public class Reservation {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    @ManyToOne @JoinColumn(name = "usuario_id") private User reserver;

    @ManyToOne @JoinColumn(name = "sala_id") private Room reserved;

    @Column(name = "inicio") private LocalDateTime start;

    @Column(name = "fim") private LocalDateTime end;

    @Column(name = "ativa") private Boolean active;

    public Reservation (Room reservedRoom, User reserverUser, LocalDateTime startTime, LocalDateTime endTime, Boolean activity) {

        reserved = reservedRoom;

        reserver = reserverUser;

        start = startTime;

        end = endTime;

        active = activity;
    }

    public Reservation (DataReservationRegistry data) {

        this(data.reserved(), data.reserver(), data.start(), data.end(), true);
    }

    @Deprecated public Reservation () {}

    public Long getId () { return id; }

    public void setId (Long newId) { id = newId; }

    public User getReserver () { return reserver; }

    public void setReserver (User newReserver) { reserver = newReserver; }

    public Room getReserved () { return reserved; }

    public void setReserved (Room newReserved) { reserved = newReserved; }

    public LocalDateTime getStart () { return start; }

    public void setStart (LocalDateTime newStart) { start = newStart; }

    public LocalDateTime getEnd () { return end; }

    public void setEnd (LocalDateTime newEnd) { end = newEnd; }

    public Boolean getActive () { return active; }

    public void setActive (Boolean activity) { active = activity; }
}