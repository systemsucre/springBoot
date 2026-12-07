package com.example.market_service.mapper;

import java.util.List;

import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.example.market_service.dto.usuarios.UsuarioRequestDto;
import com.example.market_service.dto.usuarios.UsuarioResponseDto;
import com.example.market_service.entities.Usuario;

public interface UsuarioMapper {

    @Mapping(source = "nombre", target = "username")

    UsuarioResponseDto toRespondeDto(Usuario usuario);

    List<UsuarioResponseDto> toResponseDtoList(List<Usuario> usuarios);

    @Mapping(target = "id", ignore = true)
    Usuario toEntity(UsuarioRequestDto dto);

    @Mapping(target = "id", ignore = true)
    void updateEntityfromDto( UsuarioRequestDto dto, @MappingTarget Usuario usuario);
}
