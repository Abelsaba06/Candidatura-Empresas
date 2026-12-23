package com.abelsaba.candidaturas.repository;

import com.abelsaba.candidaturas.entity.Candidatura;
import com.abelsaba.candidaturas.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CandidaturaRepository extends JpaRepository<Candidatura, Long> {
    List<Candidatura> findByUsuarioOrderByCreadaEnDesc(Usuario usuario);
    Optional<Candidatura> findByIdAndUsuario(Long id, Usuario usuario);

}
