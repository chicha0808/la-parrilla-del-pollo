package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.MovimientoCaja;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MovimientoCaja entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MovimientoCajaRepository extends JpaRepository<MovimientoCaja, Long>, JpaSpecificationExecutor<MovimientoCaja> {}
