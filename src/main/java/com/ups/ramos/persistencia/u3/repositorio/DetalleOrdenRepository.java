package com.ups.ramos.persistencia.u3.repositorio;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ups.ramos.persistencia.u3.modelo.DetalleOrden;
import com.ups.ramos.persistencia.u3.modelo.Producto;

public interface DetalleOrdenRepository extends JpaRepository<DetalleOrden, Long> {

	@Query(
			value = """
					SELECT d.producto FROM DetalleOrden d
					JOIN d.orden o
					WHERE o.fechaOrden BETWEEN :desde AND :hasta
					GROUP BY d.producto
					ORDER BY SUM(d.cantidad) DESC
					""",
			countQuery = """
					SELECT COUNT(DISTINCT d.producto.id) FROM DetalleOrden d
					JOIN d.orden o
					WHERE o.fechaOrden BETWEEN :desde AND :hasta
					""")
	Page<Producto> productosMasSolicitados(
			@Param("desde") LocalDate desde,
			@Param("hasta") LocalDate hasta,
			Pageable pageable);
}
