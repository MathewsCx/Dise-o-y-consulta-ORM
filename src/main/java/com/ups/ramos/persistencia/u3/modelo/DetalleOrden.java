package com.ups.ramos.persistencia.u3.modelo;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "detalles_orden")
@Getter
@Setter
@NoArgsConstructor
public class DetalleOrden {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	@Min(1)
	@Column(nullable = false)
	private Integer cantidad;

	@NotNull
	@Column(nullable = false, precision = 14, scale = 2)
	private BigDecimal subtotal;

	@NotNull
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "orden_id", nullable = false)
	private OrdenCompra orden;

	@NotNull
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "producto_id", nullable = false)
	private Producto producto;

	public DetalleOrden(Integer cantidad, Producto producto) {
		this.cantidad = cantidad;
		this.producto = producto;
		this.subtotal = producto.getPrecioUnitario().multiply(BigDecimal.valueOf(cantidad));
	}
}
