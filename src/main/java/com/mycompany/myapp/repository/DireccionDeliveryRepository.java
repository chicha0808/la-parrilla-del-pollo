package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.DireccionDelivery;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DireccionDelivery entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DireccionDeliveryRepository extends JpaRepository<DireccionDelivery, Long> {}
