package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.TurnoCaja;
import com.mycompany.myapp.repository.TurnoCajaRepository;
import com.mycompany.myapp.service.TurnoCajaService;
import com.mycompany.myapp.service.dto.TurnoCajaDTO;
import com.mycompany.myapp.service.mapper.TurnoCajaMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.TurnoCaja}.
 */
@Service
@Transactional
public class TurnoCajaServiceImpl implements TurnoCajaService {

    private static final Logger LOG = LoggerFactory.getLogger(TurnoCajaServiceImpl.class);

    private final TurnoCajaRepository turnoCajaRepository;

    private final TurnoCajaMapper turnoCajaMapper;

    public TurnoCajaServiceImpl(TurnoCajaRepository turnoCajaRepository, TurnoCajaMapper turnoCajaMapper) {
        this.turnoCajaRepository = turnoCajaRepository;
        this.turnoCajaMapper = turnoCajaMapper;
    }

    @Override
    public TurnoCajaDTO save(TurnoCajaDTO turnoCajaDTO) {
        LOG.debug("Request to save TurnoCaja : {}", turnoCajaDTO);
        TurnoCaja turnoCaja = turnoCajaMapper.toEntity(turnoCajaDTO);
        turnoCaja = turnoCajaRepository.save(turnoCaja);
        return turnoCajaMapper.toDto(turnoCaja);
    }

    @Override
    public TurnoCajaDTO update(TurnoCajaDTO turnoCajaDTO) {
        LOG.debug("Request to update TurnoCaja : {}", turnoCajaDTO);
        TurnoCaja turnoCaja = turnoCajaMapper.toEntity(turnoCajaDTO);
        turnoCaja = turnoCajaRepository.save(turnoCaja);
        return turnoCajaMapper.toDto(turnoCaja);
    }

    @Override
    public Optional<TurnoCajaDTO> partialUpdate(TurnoCajaDTO turnoCajaDTO) {
        LOG.debug("Request to partially update TurnoCaja : {}", turnoCajaDTO);

        return turnoCajaRepository
            .findById(turnoCajaDTO.getId())
            .map(existingTurnoCaja -> {
                turnoCajaMapper.partialUpdate(existingTurnoCaja, turnoCajaDTO);

                return existingTurnoCaja;
            })
            .map(turnoCajaRepository::save)
            .map(turnoCajaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TurnoCajaDTO> findOne(Long id) {
        LOG.debug("Request to get TurnoCaja : {}", id);
        return turnoCajaRepository.findById(id).map(turnoCajaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TurnoCaja : {}", id);
        turnoCajaRepository.deleteById(id);
    }
}
