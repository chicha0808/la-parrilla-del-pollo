package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.ItemCombo;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ItemCombo entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ItemComboRepository extends JpaRepository<ItemCombo, Long> {}
