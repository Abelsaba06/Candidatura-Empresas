package com.abelsaba.candidaturas.controller.service;

import com.abelsaba.candidaturas.entity.Usuario;
import com.abelsaba.candidaturas.repository.UsuarioRepository;
import com.abelsaba.candidaturas.request.PerfilRequest;
import com.abelsaba.candidaturas.response.PerfilResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PerfilService {

    private final UsuarioRepository usuarioRepository;

    public PerfilService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public PerfilResponse obtener(Usuario usuario) {
        return PerfilResponse.desde(usuario);
    }

    @Transactional
    public PerfilResponse actualizar(Usuario usuario, PerfilRequest request) {
        String perfil = request.perfilProfesional();

        if (perfil == null || perfil.isBlank()) {
            usuario.setPerfilProfesional(null);
        } else {
            usuario.setPerfilProfesional(perfil.trim());
        }

        Usuario guardado = usuarioRepository.save(usuario);
        return PerfilResponse.desde(guardado);
    }
}