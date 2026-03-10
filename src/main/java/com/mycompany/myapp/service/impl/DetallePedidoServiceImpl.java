package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.DetallePedido;
import com.mycompany.myapp.repository.DetallePedidoRepository;
import com.mycompany.myapp.service.DetallePedidoService;
import com.mycompany.myapp.service.dto.DetallePedidoDTO;
import com.mycompany.myapp.service.mapper.DetallePedidoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.DetallePedido}.
 */
@Service
@Transactional
public class DetallePedidoServiceImpl implements DetallePedidoService {

    private static final Logger LOG = LoggerFactory.getLogger(DetallePedidoServiceImpl.class);

    private final DetallePedidoRepository detallePedidoRepository;

    private final DetallePedidoMapper detallePedidoMapper;

    public DetallePedidoServiceImpl(DetallePedidoRepository detallePedidoRepository, DetallePedidoMapper detallePedidoMapper) {
        this.detallePedidoRepository = detallePedidoRepository;
        this.detallePedidoMapper = detallePedidoMapper;
    }

    @Override
    public DetallePedidoDTO save(DetallePedidoDTO detallePedidoDTO) {
        LOG.debug("Request to save DetallePedido : {}", detallePedidoDTO);
        DetallePedido detallePedido = detallePedidoMapper.toEntity(detallePedidoDTO);
        detallePedido = detallePedidoRepository.save(detallePedido);
        return detallePedidoMapper.toDto(detallePedido);
    }

    @Override
    public DetallePedidoDTO update(DetallePedidoDTO detallePedidoDTO) {
        LOG.debug("Request to update DetallePedido : {}", detallePedidoDTO);
        DetallePedido detallePedido = detallePedidoMapper.toEntity(detallePedidoDTO);
        detallePedido = detallePedidoRepository.save(detallePedido);
        return detallePedidoMapper.toDto(detallePedido);
    }

    @Override
    public Optional<DetallePedidoDTO> partialUpdate(DetallePedidoDTO detallePedidoDTO) {
        LOG.debug("Request to partially update DetallePedido : {}", detallePedidoDTO);

        return detallePedidoRepository
            .findById(detallePedidoDTO.getId())
            .map(existingDetallePedido -> {
                detallePedidoMapper.partialUpdate(existingDetallePedido, detallePedidoDTO);

                return existingDetallePedido;
            })
            .map(detallePedidoRepository::save)
            .map(detallePedidoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DetallePedidoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all DetallePedidos");
        return detallePedidoRepository.findAll(pageable).map(detallePedidoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DetallePedidoDTO> findOne(Long id) {
        LOG.debug("Request to get DetallePedido : {}", id);
        return detallePedidoRepository.findById(id).map(detallePedidoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DetallePedido : {}", id);
        detallePedidoRepository.deleteById(id);
    }
}
