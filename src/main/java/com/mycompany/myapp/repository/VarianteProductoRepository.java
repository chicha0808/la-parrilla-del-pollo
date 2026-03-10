package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.VarianteProducto;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the VarianteProducto entity.
 */
@SuppressWarnings("unused")
@Repository
public interface VarianteProductoRepository extends JpaRepository<VarianteProducto, Long> {}
