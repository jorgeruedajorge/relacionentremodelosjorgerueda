package com.jr.arenagg.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private int edad;
    //private String nombreEquipo;

    @ManyToOne
    @JoinColumn(name = "equipo_id")
    private Equipo equipo;

    @OneToOne
    @JoinColumn(name = "perfil_id")
    private PerfilGamer perfil;
}
