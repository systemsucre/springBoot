package com.example.market_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.market_service.dto.usuarios.UsuarioRequestDto;
import com.example.market_service.dto.usuarios.UsuarioResponseDto;
import com.example.market_service.entities.Usuario;
import com.example.market_service.mapper.UsuarioMapper;
import com.example.market_service.repository.UsuarioRepository;
import com.example.market_service.service.spec.IUsuarioService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UsuarioService implements IUsuarioService {

   private final UsuarioRepository usuarioRepository;
   private final UsuarioMapper usuarioMapper;

   @Override
   public List<UsuarioResponseDto> getAllUsuarios() {
      return usuarioMapper.toResponseDtoList(usuarioRepository.findAll());
   }

   @Override
   public UsuarioResponseDto getUsuarioById(Integer id) {
      return usuarioRepository.findById(id)
            .map(usuarioMapper::toRespondeDto)
            .orElse(null);
   }

   @Override
   public UsuarioResponseDto createUsuario(UsuarioRequestDto dto) {
      Usuario usuario = usuarioMapper.toEntity(dto);
      return usuarioMapper.toRespondeDto(usuarioRepository.save(usuario));

   }

   @Override
   public UsuarioResponseDto updateUsuario(Integer id, UsuarioRequestDto dto) {
      Usuario usuarioRetrieved = usuarioRepository.findById(id).orElse(null);
      if (usuarioRetrieved == null) {
         return null;
      }
      usuarioMapper.updateEntityfromDto(dto, usuarioRetrieved);
      return usuarioMapper.toRespondeDto(usuarioRepository.save(usuarioRetrieved));

   }

   @Override
   public void deleteUsuario(Integer id) {
      usuarioRepository.deleteById(id);
   }

}
