package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.ItemCombo;
import com.mycompany.myapp.repository.ItemComboRepository;
import com.mycompany.myapp.service.ItemComboService;
import com.mycompany.myapp.service.dto.ItemComboDTO;
import com.mycompany.myapp.service.mapper.ItemComboMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.ItemCombo}.
 */
@Service
@Transactional
public class ItemComboServiceImpl implements ItemComboService {

    private static final Logger LOG = LoggerFactory.getLogger(ItemComboServiceImpl.class);

    private final ItemComboRepository itemComboRepository;

    private final ItemComboMapper itemComboMapper;

    public ItemComboServiceImpl(ItemComboRepository itemComboRepository, ItemComboMapper itemComboMapper) {
        this.itemComboRepository = itemComboRepository;
        this.itemComboMapper = itemComboMapper;
    }

    @Override
    public ItemComboDTO save(ItemComboDTO itemComboDTO) {
        LOG.debug("Request to save ItemCombo : {}", itemComboDTO);
        ItemCombo itemCombo = itemComboMapper.toEntity(itemComboDTO);
        itemCombo = itemComboRepository.save(itemCombo);
        return itemComboMapper.toDto(itemCombo);
    }

    @Override
    public ItemComboDTO update(ItemComboDTO itemComboDTO) {
        LOG.debug("Request to update ItemCombo : {}", itemComboDTO);
        ItemCombo itemCombo = itemComboMapper.toEntity(itemComboDTO);
        itemCombo = itemComboRepository.save(itemCombo);
        return itemComboMapper.toDto(itemCombo);
    }

    @Override
    public Optional<ItemComboDTO> partialUpdate(ItemComboDTO itemComboDTO) {
        LOG.debug("Request to partially update ItemCombo : {}", itemComboDTO);

        return itemComboRepository
            .findById(itemComboDTO.getId())
            .map(existingItemCombo -> {
                itemComboMapper.partialUpdate(existingItemCombo, itemComboDTO);

                return existingItemCombo;
            })
            .map(itemComboRepository::save)
            .map(itemComboMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ItemComboDTO> findAll() {
        LOG.debug("Request to get all ItemCombos");
        return itemComboRepository.findAll().stream().map(itemComboMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ItemComboDTO> findOne(Long id) {
        LOG.debug("Request to get ItemCombo : {}", id);
        return itemComboRepository.findById(id).map(itemComboMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ItemCombo : {}", id);
        itemComboRepository.deleteById(id);
    }
}
