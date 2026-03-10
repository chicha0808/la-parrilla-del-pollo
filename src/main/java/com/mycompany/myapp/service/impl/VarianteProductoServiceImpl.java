package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.VarianteProducto;
import com.mycompany.myapp.repository.VarianteProductoRepository;
import com.mycompany.myapp.service.VarianteProductoService;
import com.mycompany.myapp.service.dto.VarianteProductoDTO;
import com.mycompany.myapp.service.mapper.VarianteProductoMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.VarianteProducto}.
 */
@Service
@Transactional
public class VarianteProductoServiceImpl implements VarianteProductoService {

    private static final Logger LOG = LoggerFactory.getLogger(VarianteProductoServiceImpl.class);

    private final VarianteProductoRepository varianteProductoRepository;

    private final VarianteProductoMapper varianteProductoMapper;

    public VarianteProductoServiceImpl(
        VarianteProductoRepository varianteProductoRepository,
        VarianteProductoMapper varianteProductoMapper
    ) {
        this.varianteProductoRepository = varianteProductoRepository;
        this.varianteProductoMapper = varianteProductoMapper;
    }

    @Override
    public VarianteProductoDTO save(VarianteProductoDTO varianteProductoDTO) {
        LOG.debug("Request to save VarianteProducto : {}", varianteProductoDTO);
        VarianteProducto varianteProducto = varianteProductoMapper.toEntity(varianteProductoDTO);
        varianteProducto = varianteProductoRepository.save(varianteProducto);
        return varianteProductoMapper.toDto(varianteProducto);
    }

    @Override
    public VarianteProductoDTO update(VarianteProductoDTO varianteProductoDTO) {
        LOG.debug("Request to update VarianteProducto : {}", varianteProductoDTO);
        VarianteProducto varianteProducto = varianteProductoMapper.toEntity(varianteProductoDTO);
        varianteProducto = varianteProductoRepository.save(varianteProducto);
        return varianteProductoMapper.toDto(varianteProducto);
    }

    @Override
    public Optional<VarianteProductoDTO> partialUpdate(VarianteProductoDTO varianteProductoDTO) {
        LOG.debug("Request to partially update VarianteProducto : {}", varianteProductoDTO);

        return varianteProductoRepository
            .findById(varianteProductoDTO.getId())
            .map(existingVarianteProducto -> {
                varianteProductoMapper.partialUpdate(existingVarianteProducto, varianteProductoDTO);

                return existingVarianteProducto;
            })
            .map(varianteProductoRepository::save)
            .map(varianteProductoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VarianteProductoDTO> findAll() {
        LOG.debug("Request to get all VarianteProductos");
        return varianteProductoRepository
            .findAll()
            .stream()
            .map(varianteProductoMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<VarianteProductoDTO> findOne(Long id) {
        LOG.debug("Request to get VarianteProducto : {}", id);
        return varianteProductoRepository.findById(id).map(varianteProductoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete VarianteProducto : {}", id);
        varianteProductoRepository.deleteById(id);
    }
}
