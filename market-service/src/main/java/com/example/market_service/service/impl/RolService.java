package com.example.market_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.market_service.dto.roles.RolRequestDto;
import com.example.market_service.dto.roles.RolResponseDto;
import com.example.market_service.entities.Rol;
import com.example.market_service.repository.RolRepository;
import com.example.market_service.service.spec.IRolService;

@Service
public class RolService implements IRolService {

    private final RolRepository rolRepository;

    RolService(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public List<RolResponseDto> getAllRoles() {
        return rolRepository.findAll().stream()
                .map(RolResponseDto::fromEntity)
                .toList();
    }

    @Override
    public RolResponseDto getRolById(Integer id) {
        return rolRepository.findById(id)
                .map(RolResponseDto::fromEntity)
                .orElse(null);
    }

    @Override
    public RolResponseDto saveRol(RolRequestDto rol) {
        Rol rolToSave = RolRequestDto.toEntity(rol);

        return RolResponseDto.fromEntity(rolRepository.save(rolToSave));
    }

    @Override
    public RolResponseDto updateRol(Integer id, RolRequestDto rol) {
        Rol existingRol = rolRepository.findById(id).orElse(null);
        if (existingRol == null) {
            return null;
        }
        existingRol.setNombres(rol.getNombres());
        existingRol.setDescripcion(rol.getDescripcion());
        // rolRepository.save(existingRol);
        return RolResponseDto.fromEntity(existingRol);
    }

    @Override
    public void deleteRol(Integer id) {
        rolRepository.deleteById(id);
    }

}
