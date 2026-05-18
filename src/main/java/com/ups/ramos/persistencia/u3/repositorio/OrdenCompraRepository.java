package com.ups.ramos.persistencia.u3.repositorio;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ups.ramos.persistencia.u3.modelo.EstadoOrden;
import com.ups.ramos.persistencia.u3.modelo.OrdenCompra;

public interface OrdenCompraRepository extends JpaRepository<OrdenCompra, Long> {

	@Query("""
			SELECT o FROM OrdenCompra o
			WHERE o.proveedor.id = :proveedorId
			  AND o.fechaOrden BETWEEN :desde AND :hasta
			  AND o.estado = :estado
			ORDER BY o.fechaOrden DESC, o.numeroOrden ASC
			""")
	Page<OrdenCompra> buscarPorProveedorPeriodoYEstado(
			@Param("proveedorId") Long proveedorId,
			@Param("desde") LocalDate desde,
			@Param("hasta") LocalDate hasta,
			@Param("estado") EstadoOrden estado,
			Pageable pageable);
}
