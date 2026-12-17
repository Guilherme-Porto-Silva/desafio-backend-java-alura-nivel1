package Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.room.DataRoomRegistry;
import jakarta.persistence.*;

@Entity

@Table(name = "salas")

public class Room {
    
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    
    @Column(name = "nome") private String name;

    @Column(name = "capacidade") private Integer capacity;

    @Column(name = "ativa") private Boolean active;

    public Room (String roomName, Integer roomCapacity, Boolean activity) {
        
        name = roomName;
        
        capacity = roomCapacity;

        active = activity;
    }

    public Room (DataRoomRegistry data) {

        this(data.name(), data.capacity(), true);
    }

    @Deprecated public Room () {}

    public Long getId () { return id; }

    public void setId (Long newId) { id = newId; }

    public String getName () { return name; }

    public void setName (String newName) { name = newName; }

    public Integer getCapacity () { return capacity; }

    public void setCapacity (Integer newCapacity) { capacity = newCapacity; }

    public Boolean getActive () { return active; }

    public void setActive (Boolean activity) { active = activity; }
}