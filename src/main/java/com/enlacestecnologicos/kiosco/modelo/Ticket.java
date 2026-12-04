package com.enlacestecnologicos.kiosco.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="tickets")
@Getter
@Setter
@NoArgsConstructor
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(nullable = false)
    private LocalDateTime fechaYHora;
    @Column(nullable = false)
    private double total;

    @ManyToOne
    @JoinColumn(name="venta_id")
    private Venta venta;

    public Ticket(LocalDateTime fecha,double total,String hora,Venta venta) {
        this.fechaYHora = fecha;
        this.total= total;
        this.venta = venta;
    }

}
