package com.ups.ramos.persistencia.u3.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ordenes_compra")
@Getter
@Setter
@NoArgsConstructor
public class OrdenCompra {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Size(max = 20)
	@Column(name = "numero_orden", nullable = false, unique = true, length = 20)
	private String numeroOrden;

	@NotNull
	@Column(name = "fecha_orden", nullable = false)
	private LocalDate fechaOrden;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private EstadoOrden estado;

	@NotNull
	@Column(name = "total_orden", nullable = false, precision = 14, scale = 2)
	private BigDecimal totalOrden;

	@NotNull
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "proveedor_id", nullable = false)
	private Proveedor proveedor;

	@OneToMany(mappedBy = "orden", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<DetalleOrden> detalles = new ArrayList<>();

	@OneToOne(mappedBy = "orden", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private ComprobanteRecepcion comprobante;

	public OrdenCompra(String numeroOrden, LocalDate fechaOrden, EstadoOrden estado, Proveedor proveedor) {
		this.numeroOrden = numeroOrden;
		this.fechaOrden = fechaOrden;
		this.estado = estado;
		this.proveedor = proveedor;
		this.totalOrden = BigDecimal.ZERO;
	}

	public void agregarDetalle(DetalleOrden detalle) {
		detalles.add(detalle);
		detalle.setOrden(this);
		totalOrden = totalOrden.add(detalle.getSubtotal());
	}

	public void asignarComprobante(ComprobanteRecepcion comprobante) {
		this.comprobante = comprobante;
		comprobante.setOrden(this);
	}
}
