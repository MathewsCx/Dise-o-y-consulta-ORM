package com.ups.ramos.persistencia.u3;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;

import com.ups.ramos.persistencia.u3.modelo.EstadoOrden;
import com.ups.ramos.persistencia.u3.repositorio.DetalleOrdenRepository;
import com.ups.ramos.persistencia.u3.repositorio.OrdenCompraRepository;
import com.ups.ramos.persistencia.u3.repositorio.ProductoRepository;

@SpringBootTest
@ActiveProfiles("demo")
class ConsultasJpqlTest {

	@Autowired
	private ProductoRepository productoRepository;

	@Autowired
	private OrdenCompraRepository ordenCompraRepository;

	@Autowired
	private DetalleOrdenRepository detalleOrdenRepository;

	@BeforeEach
	void esperarDatosDemo() {
		assertThat(productoRepository.count()).isPositive();
	}

	@Test
	void consultaStockBajoPorCategoria() {
		var pagina = productoRepository.listarStockBajoPorCategoria(2L, 10, PageRequest.of(0, 5));
		assertThat(pagina.getContent()).isNotEmpty();
		assertThat(pagina.getContent().get(0).getStock()).isLessThan(10);
	}

	@Test
	void consultaOrdenesPorProveedorYPeriodo() {
		var pagina = ordenCompraRepository.buscarPorProveedorPeriodoYEstado(
				1L,
				LocalDate.of(2026, 1, 1),
				LocalDate.of(2026, 12, 31),
				EstadoOrden.RECIBIDA,
				PageRequest.of(0, 10));
		assertThat(pagina.getTotalElements()).isEqualTo(1);
	}

	@Test
	void consultaProductosMasSolicitados() {
		var pagina = detalleOrdenRepository.productosMasSolicitados(
				LocalDate.of(2026, 1, 1),
				LocalDate.of(2026, 12, 31),
				PageRequest.of(0, 5));
		assertThat(pagina.getContent()).hasSizeGreaterThanOrEqualTo(2);
	}
}
