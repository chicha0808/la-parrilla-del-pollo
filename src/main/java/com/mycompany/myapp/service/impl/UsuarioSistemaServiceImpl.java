package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.UsuarioSistema;
import com.mycompany.myapp.repository.UsuarioSistemaRepository;
import com.mycompany.myapp.service.UsuarioSistemaService;
import com.mycompany.myapp.service.dto.UsuarioSistemaDTO;
import com.mycompany.myapp.service.mapper.UsuarioSistemaMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.UsuarioSistema}.
 */
@Service
@Transactional
public class UsuarioSistemaServiceImpl implements UsuarioSistemaService {

    private static final Logger LOG = LoggerFactory.getLogger(UsuarioSistemaServiceImpl.class);

    private final UsuarioSistemaRepository usuarioSistemaRepository;

    private final UsuarioSistemaMapper usuarioSistemaMapper;

    public UsuarioSistemaServiceImpl(UsuarioSistemaRepository usuarioSistemaRepository, UsuarioSistemaMapper usuarioSistemaMapper) {
        this.usuarioSistemaRepository = usuarioSistemaRepository;
        this.usuarioSistemaMapper = usuarioSistemaMapper;
    }

    @Override
    public UsuarioSistemaDTO save(UsuarioSistemaDTO usuarioSistemaDTO) {
        LOG.debug("Request to save UsuarioSistema : {}", usuarioSistemaDTO);
        UsuarioSistema usuarioSistema = usuarioSistemaMapper.toEntity(usuarioSistemaDTO);
        usuarioSistema = usuarioSistemaRepository.save(usuarioSistema);
        return usuarioSistemaMapper.toDto(usuarioSistema);
    }

    @Override
    public UsuarioSistemaDTO update(UsuarioSistemaDTO usuarioSistemaDTO) {
        LOG.debug("Request to update UsuarioSistema : {}", usuarioSistemaDTO);
        UsuarioSistema usuarioSistema = usuarioSistemaMapper.toEntity(usuarioSistemaDTO);
        usuarioSistema = usuarioSistemaRepository.save(usuarioSistema);
        return usuarioSistemaMapper.toDto(usuarioSistema);
    }

    @Override
    public Optional<UsuarioSistemaDTO> partialUpdate(UsuarioSistemaDTO usuarioSistemaDTO) {
        LOG.debug("Request to partially update UsuarioSistema : {}", usuarioSistemaDTO);

        return usuarioSistemaRepository
            .findById(usuarioSistemaDTO.getId())
            .map(existingUsuarioSistema -> {
                usuarioSistemaMapper.partialUpdate(existingUsuarioSistema, usuarioSistemaDTO);

                return existingUsuarioSistema;
            })
            .map(usuarioSistemaRepository::save)
            .map(usuarioSistemaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioSistemaDTO> findAll() {
        LOG.debug("Request to get all UsuarioSistemas");
        return usuarioSistemaRepository
            .findAll()
            .stream()
            .map(usuarioSistemaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UsuarioSistemaDTO> findOne(Long id) {
        LOG.debug("Request to get UsuarioSistema : {}", id);
        return usuarioSistemaRepository.findById(id).map(usuarioSistemaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete UsuarioSistema : {}", id);
        usuarioSistemaRepository.deleteById(id);
    }
}
