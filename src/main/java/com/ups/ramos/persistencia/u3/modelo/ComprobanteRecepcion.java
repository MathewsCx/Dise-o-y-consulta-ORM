package com.ups.ramos.persistencia.u3.modelo;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "comprobantes_recepcion")
@Getter
@Setter
@NoArgsConstructor
public class ComprobanteRecepcion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Size(max = 30)
	@Column(name = "numero_comprobante", nullable = false, unique = true, length = 30)
	private String numeroComprobante;

	@NotNull
	@Column(name = "fecha_recepcion", nullable = false)
	private LocalDate fechaRecepcion;

	@Size(max = 200)
	private String observaciones;

	@NotNull
	@OneToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "orden_id", nullable = false, unique = true)
	private OrdenCompra orden;

	public ComprobanteRecepcion(String numeroComprobante, LocalDate fechaRecepcion, String observaciones) {
		this.numeroComprobante = numeroComprobante;
		this.fechaRecepcion = fechaRecepcion;
		this.observaciones = observaciones;
	}
}
