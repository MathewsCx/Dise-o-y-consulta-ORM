package com.ups.ramos.persistencia.u3.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ups.ramos.persistencia.u3.modelo.Proveedor;

public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
}
