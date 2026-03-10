package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.Ambiente;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Ambiente entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AmbienteRepository extends JpaRepository<Ambiente, Long> {}
