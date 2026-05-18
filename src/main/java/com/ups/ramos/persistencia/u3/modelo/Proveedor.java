package com.ups.ramos.persistencia.u3.modelo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "proveedores")
@Getter
@Setter
@NoArgsConstructor
public class Proveedor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Size(min = 10, max = 13)
	@Column(nullable = false, unique = true, length = 13)
	private String ruc;

	@NotBlank
	@Size(max = 150)
	@Column(name = "razon_social", nullable = false, length = 150)
	private String razonSocial;

	@Size(max = 20)
	private String telefono;

	@Email
	@Size(max = 120)
	private String email;

	@ManyToMany(mappedBy = "proveedores")
	private Set<Producto> productos = new HashSet<>();

	@OneToMany(mappedBy = "proveedor")
	private List<OrdenCompra> ordenes = new ArrayList<>();

	public Proveedor(String ruc, String razonSocial, String telefono, String email) {
		this.ruc = ruc;
		this.razonSocial = razonSocial;
		this.telefono = telefono;
		this.email = email;
	}
}
