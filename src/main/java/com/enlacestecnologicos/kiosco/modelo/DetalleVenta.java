package com.enlacestecnologicos.kiosco.modelo;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.LinkedList;
import java.util.List;

@Entity
@Table(name="detalles_venta")
@Setter
@Getter
@NoArgsConstructor
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private int cantidad;

    private double precioUnitario;// Se podría sacar el precio directo de Producto, pero si más adelante
                                  // se cambia el precio, también se va cambiar acá y no debe pasar

    @ManyToOne
    @JoinColumn(name="producto_id", nullable = false)
    private Producto producto;

    @ManyToOne
    @JoinColumn(name="venta_id", nullable = false)
    private Venta venta;

    public DetalleVenta(Venta venta) {
        this.venta = venta;
    }

    public DetalleVenta(Producto producto, int cantidad, Venta venta) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.getPrecio();
        this.venta = venta;
    }


}
