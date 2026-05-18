package com.ups.ramos.persistencia.u3.repositorio;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ups.ramos.persistencia.u3.modelo.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

	@Query("""
			SELECT p FROM Producto p
			WHERE p.categoria.id = :categoriaId
			  AND p.stock < :stockMaximo
			ORDER BY p.nombre ASC
			""")
	Page<Producto> listarStockBajoPorCategoria(
			@Param("categoriaId") Long categoriaId,
			@Param("stockMaximo") Integer stockMaximo,
			Pageable pageable);
}
