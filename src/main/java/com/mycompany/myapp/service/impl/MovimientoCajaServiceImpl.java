package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.MovimientoCaja;
import com.mycompany.myapp.repository.MovimientoCajaRepository;
import com.mycompany.myapp.service.MovimientoCajaService;
import com.mycompany.myapp.service.dto.MovimientoCajaDTO;
import com.mycompany.myapp.service.mapper.MovimientoCajaMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.MovimientoCaja}.
 */
@Service
@Transactional
public class MovimientoCajaServiceImpl implements MovimientoCajaService {

    private static final Logger LOG = LoggerFactory.getLogger(MovimientoCajaServiceImpl.class);

    private final MovimientoCajaRepository movimientoCajaRepository;

    private final MovimientoCajaMapper movimientoCajaMapper;

    public MovimientoCajaServiceImpl(MovimientoCajaRepository movimientoCajaRepository, MovimientoCajaMapper movimientoCajaMapper) {
        this.movimientoCajaRepository = movimientoCajaRepository;
        this.movimientoCajaMapper = movimientoCajaMapper;
    }

    @Override
    public MovimientoCajaDTO save(MovimientoCajaDTO movimientoCajaDTO) {
        LOG.debug("Request to save MovimientoCaja : {}", movimientoCajaDTO);
        MovimientoCaja movimientoCaja = movimientoCajaMapper.toEntity(movimientoCajaDTO);
        movimientoCaja = movimientoCajaRepository.save(movimientoCaja);
        return movimientoCajaMapper.toDto(movimientoCaja);
    }

    @Override
    public MovimientoCajaDTO update(MovimientoCajaDTO movimientoCajaDTO) {
        LOG.debug("Request to update MovimientoCaja : {}", movimientoCajaDTO);
        MovimientoCaja movimientoCaja = movimientoCajaMapper.toEntity(movimientoCajaDTO);
        movimientoCaja = movimientoCajaRepository.save(movimientoCaja);
        return movimientoCajaMapper.toDto(movimientoCaja);
    }

    @Override
    public Optional<MovimientoCajaDTO> partialUpdate(MovimientoCajaDTO movimientoCajaDTO) {
        LOG.debug("Request to partially update MovimientoCaja : {}", movimientoCajaDTO);

        return movimientoCajaRepository
            .findById(movimientoCajaDTO.getId())
            .map(existingMovimientoCaja -> {
                movimientoCajaMapper.partialUpdate(existingMovimientoCaja, movimientoCajaDTO);

                return existingMovimientoCaja;
            })
            .map(movimientoCajaRepository::save)
            .map(movimientoCajaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MovimientoCajaDTO> findOne(Long id) {
        LOG.debug("Request to get MovimientoCaja : {}", id);
        return movimientoCajaRepository.findById(id).map(movimientoCajaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MovimientoCaja : {}", id);
        movimientoCajaRepository.deleteById(id);
    }
}
