package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.UsuarioSistema;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the UsuarioSistema entity.
 */
@SuppressWarnings("unused")
@Repository
public interface UsuarioSistemaRepository extends JpaRepository<UsuarioSistema, Long> {}
