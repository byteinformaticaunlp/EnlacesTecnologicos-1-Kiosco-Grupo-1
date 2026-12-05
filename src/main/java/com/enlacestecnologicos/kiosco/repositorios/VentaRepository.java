package com.enlacestecnologicos.kiosco.repositorios;

import com.enlacestecnologicos.kiosco.modelo.MetodoDePago;
import com.enlacestecnologicos.kiosco.modelo.Usuario;
import com.enlacestecnologicos.kiosco.modelo.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface VentaRepository extends JpaRepository<Venta,Integer> {

    public List<Venta> findByFechaGreaterThan(LocalDateTime fecha);

    public List<Venta> findByFechaLessThan(LocalDateTime fecha);

    public List<Venta> findByUsuario(Usuario usuario);

    public List<Venta> findByCaja(int caja);

    public List<Venta> findByMetodo(MetodoDePago metodo);


}
