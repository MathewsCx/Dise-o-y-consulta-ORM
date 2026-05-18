package com.ups.ramos.persistencia.u3.config;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.ups.ramos.persistencia.u3.modelo.Categoria;
import com.ups.ramos.persistencia.u3.modelo.ComprobanteRecepcion;
import com.ups.ramos.persistencia.u3.modelo.DetalleOrden;
import com.ups.ramos.persistencia.u3.modelo.EstadoOrden;
import com.ups.ramos.persistencia.u3.modelo.OrdenCompra;
import com.ups.ramos.persistencia.u3.modelo.Producto;
import com.ups.ramos.persistencia.u3.modelo.Proveedor;
import com.ups.ramos.persistencia.u3.repositorio.CategoriaRepository;
import com.ups.ramos.persistencia.u3.repositorio.OrdenCompraRepository;
import com.ups.ramos.persistencia.u3.repositorio.ProductoRepository;
import com.ups.ramos.persistencia.u3.repositorio.ProveedorRepository;

@Configuration
@Profile("demo")
public class CargaDatosDemo {

	@Bean
	CommandLineRunner poblarDatos(
			CategoriaRepository categoriaRepo,
			ProveedorRepository proveedorRepo,
			ProductoRepository productoRepo,
			OrdenCompraRepository ordenRepo) {
		return args -> {
			if (categoriaRepo.count() > 0) {
				return;
			}

			Categoria oficina = categoriaRepo.save(new Categoria("Oficina", "Articulos de escritorio"));
			Categoria hardware = categoriaRepo.save(new Categoria("Hardware", "Equipos y componentes"));

			Proveedor techSur = proveedorRepo.save(
					new Proveedor("1790012345001", "TechSur Cia. Ltda.", "022334455", "ventas@techsur.ec"));
			Proveedor papelera = proveedorRepo.save(
					new Proveedor("1790098765001", "Papelera Andina", "022667788", "pedidos@andina.ec"));

			Producto laptop = new Producto("HW-001", "Laptop 14 pulgadas", new BigDecimal("780.00"), 8, hardware);
			Producto mouse = new Producto("HW-002", "Mouse inalambrico", new BigDecimal("18.50"), 3, hardware);
			Producto resma = new Producto("OF-010", "Resma carta 500 hojas", new BigDecimal("4.25"), 2, oficina);

			laptop.agregarProveedor(techSur);
			mouse.agregarProveedor(techSur);
			resma.agregarProveedor(papelera);
			productoRepo.save(laptop);
			productoRepo.save(mouse);
			productoRepo.save(resma);

			OrdenCompra oc1 = new OrdenCompra("OC-2026-001", LocalDate.of(2026, 4, 10), EstadoOrden.RECIBIDA, techSur);
			oc1.agregarDetalle(new DetalleOrden(5, mouse));
			oc1.agregarDetalle(new DetalleOrden(2, laptop));
			oc1.asignarComprobante(new ComprobanteRecepcion(
					"CR-2026-001", LocalDate.of(2026, 4, 15), "Ingreso parcial verificado"));
			ordenRepo.save(oc1);

			OrdenCompra oc2 = new OrdenCompra("OC-2026-002", LocalDate.of(2026, 5, 2), EstadoOrden.ENVIADA, papelera);
			oc2.agregarDetalle(new DetalleOrden(40, resma));
			ordenRepo.save(oc2);
		};
	}
}
