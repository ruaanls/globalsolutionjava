package br.com.fiap.globalsolution.repository;

import br.com.fiap.globalsolution.entity.CandidateProfile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidateRepository extends JpaRepository<CandidateProfile,Long> {
    Page<CandidateProfile> findByUidUsuarioContaining(String uidUsuario, Pageable pageable);
}
