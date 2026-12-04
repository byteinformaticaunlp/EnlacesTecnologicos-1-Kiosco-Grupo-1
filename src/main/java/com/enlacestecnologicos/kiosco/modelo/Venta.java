package com.enlacestecnologicos.kiosco.modelo;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="ventas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "clase_gen")
    private int id;

    @ManyToOne
    @JoinColumn(name="usuario_id")
    private Usuario usuario; // Este lo haces para saber quien realizo la venta, podemos usar la caja
                             // directamente
    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false)
    private int caja; // con este calcular por turno cuanto va
    private double total = 0;

    @ManyToOne
    @JoinColumn(name = "metodo_de_pago_id")
    private MetodoDePago metodo;

    @OneToMany(mappedBy = "venta",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleVenta> detalleVenta = new LinkedList<>();

    public Venta(Usuario usuario,LocalDateTime fecha,int caja,double total,MetodoDePago metodo,List<DetalleVenta> detalles) {
        this.usuario = usuario;
        this.fecha = fecha;
        this.caja = caja;
        this.total = total;
        this.metodo = metodo;
        this.detalleVenta = new LinkedList<>(detalles);
    }

    public void agregarDetalle(DetalleVenta detalle) {
        this.detalleVenta.add(detalle);
        detalle.setVenta(this);
    }
}
