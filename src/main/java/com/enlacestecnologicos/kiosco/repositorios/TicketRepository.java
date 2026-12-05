package com.enlacestecnologicos.kiosco.repositorios;

import com.enlacestecnologicos.kiosco.modelo.Ticket;
import com.enlacestecnologicos.kiosco.modelo.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket,Integer> {

    public List<Ticket> findByFechaYHora(LocalDateTime fecha);

    public List<Ticket> findByVenta(Venta venta);
}
