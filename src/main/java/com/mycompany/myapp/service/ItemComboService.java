package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.ItemComboDTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.ItemCombo}.
 */
public interface ItemComboService {
    /**
     * Save a itemCombo.
     *
     * @param itemComboDTO the entity to save.
     * @return the persisted entity.
     */
    ItemComboDTO save(ItemComboDTO itemComboDTO);

    /**
     * Updates a itemCombo.
     *
     * @param itemComboDTO the entity to update.
     * @return the persisted entity.
     */
    ItemComboDTO update(ItemComboDTO itemComboDTO);

    /**
     * Partially updates a itemCombo.
     *
     * @param itemComboDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ItemComboDTO> partialUpdate(ItemComboDTO itemComboDTO);

    /**
     * Get all the itemCombos.
     *
     * @return the list of entities.
     */
    List<ItemComboDTO> findAll();

    /**
     * Get the "id" itemCombo.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ItemComboDTO> findOne(Long id);

    /**
     * Delete the "id" itemCombo.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
