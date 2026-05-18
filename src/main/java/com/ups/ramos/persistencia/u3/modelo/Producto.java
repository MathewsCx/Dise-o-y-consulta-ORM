package com.ups.ramos.persistencia.u3.modelo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor
public class Producto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Size(max = 30)
	@Column(nullable = false, unique = true, length = 30)
	private String codigo;

	@NotBlank
	@Size(max = 120)
	@Column(nullable = false, length = 120)
	private String nombre;

	@NotNull
	@DecimalMin("0.01")
	@Column(name = "precio_unitario", nullable = false, precision = 12, scale = 2)
	private BigDecimal precioUnitario;

	@NotNull
	@Min(0)
	@Column(nullable = false)
	private Integer stock;

	@NotNull
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "categoria_id", nullable = false)
	private Categoria categoria;

	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(
			name = "producto_proveedor",
			joinColumns = @JoinColumn(name = "producto_id"),
			inverseJoinColumns = @JoinColumn(name = "proveedor_id"))
	private Set<Proveedor> proveedores = new HashSet<>();

	@OneToMany(mappedBy = "producto")
	private List<DetalleOrden> detalles = new ArrayList<>();

	public Producto(String codigo, String nombre, BigDecimal precioUnitario, Integer stock, Categoria categoria) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.precioUnitario = precioUnitario;
		this.stock = stock;
		this.categoria = categoria;
	}

	public void agregarProveedor(Proveedor proveedor) {
		proveedores.add(proveedor);
		proveedor.getProductos().add(this);
	}
}
