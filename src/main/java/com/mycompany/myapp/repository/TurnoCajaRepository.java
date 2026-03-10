package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.TurnoCaja;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TurnoCaja entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TurnoCajaRepository extends JpaRepository<TurnoCaja, Long>, JpaSpecificationExecutor<TurnoCaja> {}
