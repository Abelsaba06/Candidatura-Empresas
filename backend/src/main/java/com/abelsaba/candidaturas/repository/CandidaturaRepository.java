package com.abelsaba.candidaturas.repository;

import com.abelsaba.candidaturas.entity.Candidatura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidaturaRepository extends JpaRepository<Candidatura, Long> {
}
