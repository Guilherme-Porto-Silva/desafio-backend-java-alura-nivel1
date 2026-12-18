package Guigui_chan.desafio_backend_java_alura_nivel1.domain.entity;

import Guigui_chan.desafio_backend_java_alura_nivel1.domain.DTO.user.DataUserRegistry;
import jakarta.persistence.*;

@Entity

@Table(name = "usuarios")

public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    @Column(name = "nome") private String name;

    @Column(name = "email") private String email;

    @Column(name = "ativo") private Boolean active;

    public User (String userName, String userEmail, Boolean activity) {

        name = userName;

        email = userEmail;

        active = activity;
    }

    public User (DataUserRegistry data) {

        this(data.name(), data.email(), true);
    }

    @Deprecated public User () {}

    public Long getId () { return id; }

    public void setId (Long newId) { id = newId; }

    public String getName () { return name; }

    public void setName (String newName) { name = newName; }

    public String getEmail () { return email; }

    public void setEmail (String newEmail) { email = newEmail; }

    public Boolean getActive () { return active; }

    public void setActive (Boolean activity) { active = activity; }
}