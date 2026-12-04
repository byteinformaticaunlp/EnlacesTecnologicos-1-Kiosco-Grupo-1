package com.enlacestecnologicos.kiosco.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="usuarios")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(nullable = false)
    private String nombre;
    @Column(nullable = false)
    private String password;

    @ManyToOne
    @JoinColumn(name="rol_id")
    private Rol rol;

    public Usuario(String nombre,String password) {
        this.nombre = nombre;
        this.password = password;
    }

    public Usuario(String nombre, String password,Rol rol) {
        this.nombre = nombre;
        this.password = password;
        this.rol = rol;
    }
}
