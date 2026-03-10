package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.Insumo;
import com.mycompany.myapp.repository.InsumoRepository;
import com.mycompany.myapp.service.InsumoService;
import com.mycompany.myapp.service.dto.InsumoDTO;
import com.mycompany.myapp.service.mapper.InsumoMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.Insumo}.
 */
@Service
@Transactional
public class InsumoServiceImpl implements InsumoService {

    private static final Logger LOG = LoggerFactory.getLogger(InsumoServiceImpl.class);

    private final InsumoRepository insumoRepository;

    private final InsumoMapper insumoMapper;

    public InsumoServiceImpl(InsumoRepository insumoRepository, InsumoMapper insumoMapper) {
        this.insumoRepository = insumoRepository;
        this.insumoMapper = insumoMapper;
    }

    @Override
    public InsumoDTO save(InsumoDTO insumoDTO) {
        LOG.debug("Request to save Insumo : {}", insumoDTO);
        Insumo insumo = insumoMapper.toEntity(insumoDTO);
        insumo = insumoRepository.save(insumo);
        return insumoMapper.toDto(insumo);
    }

    @Override
    public InsumoDTO update(InsumoDTO insumoDTO) {
        LOG.debug("Request to update Insumo : {}", insumoDTO);
        Insumo insumo = insumoMapper.toEntity(insumoDTO);
        insumo = insumoRepository.save(insumo);
        return insumoMapper.toDto(insumo);
    }

    @Override
    public Optional<InsumoDTO> partialUpdate(InsumoDTO insumoDTO) {
        LOG.debug("Request to partially update Insumo : {}", insumoDTO);

        return insumoRepository
            .findById(insumoDTO.getId())
            .map(existingInsumo -> {
                insumoMapper.partialUpdate(existingInsumo, insumoDTO);

                return existingInsumo;
            })
            .map(insumoRepository::save)
            .map(insumoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InsumoDTO> findAll() {
        LOG.debug("Request to get all Insumos");
        return insumoRepository.findAll().stream().map(insumoMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<InsumoDTO> findOne(Long id) {
        LOG.debug("Request to get Insumo : {}", id);
        return insumoRepository.findById(id).map(insumoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Insumo : {}", id);
        insumoRepository.deleteById(id);
    }
}
