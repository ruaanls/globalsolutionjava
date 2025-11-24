package br.com.fiap.globalsolution.service;

import br.com.fiap.globalsolution.DTO.CandidateProfileDTO;
import br.com.fiap.globalsolution.entity.CandidateProfile;
import br.com.fiap.globalsolution.entity.Job;
import br.com.fiap.globalsolution.entity.JobApplication;
import br.com.fiap.globalsolution.exception.UserNotFoundException;
import br.com.fiap.globalsolution.mapper.CandidateProfileMapper;
import br.com.fiap.globalsolution.mapper.JobMapper;
import br.com.fiap.globalsolution.repository.CandidateRepository;

import java.util.Optional;
import java.util.List;

import br.com.fiap.globalsolution.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class CandidateService {
    @Autowired
    private CandidateRepository candidateRepository;
    @Autowired
    private CandidateProfileMapper candidateProfileMapper;
    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private JobMapper jobMapper;
    @Autowired
    private KafkaMessageProducer kafka;

    public CandidateProfile createCandidateProfile(CandidateProfileDTO dto) {
        CandidateProfile candidate = this.candidateProfileMapper.toEntity(dto);
        return candidateRepository.save(candidate);
    }

    public CandidateProfile getCandidateProfileById(Long id) throws Exception {
        Optional<CandidateProfile> candidate = candidateRepository.findById(id);
        if(candidate.isPresent()) {
            return candidate.get();
        } else {
            throw new UserNotFoundException("Perfil de candidato não encontrado para o ID fornecido");
        }
    }

    public Page<CandidateProfileDTO> getAllCandidateProfiles(Pageable pageable, String uidUsuario) {
        Page<CandidateProfile> page;
        if(uidUsuario != null && !uidUsuario.isEmpty()) {
            page = candidateRepository.findByUidUsuarioContaining(uidUsuario, pageable);
        } else {
            page = candidateRepository.findAll(pageable);
        }
        return page.map(CandidateProfileMapper::toDTO);
    }

    public CandidateProfile updateCandidateProfile(Long id, CandidateProfileDTO dto) throws Exception {
        Optional<CandidateProfile> optionalCandidate = candidateRepository.findById(id);
        if(optionalCandidate.isEmpty()) {
            throw new UserNotFoundException("Perfil de candidato não encontrado para o ID fornecido");
        }
        CandidateProfile existing = optionalCandidate.get();
        // Atualiza somente campos básicos para exemplo, amplie conforme o DTO
        existing.setUidUsuario(dto.getUidUsuario());
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setState(dto.getState());
        existing.setCity(dto.getCity());
        existing.setAge(dto.getAge());
        existing.setCurrentPosition(dto.getCurrentPosition());
        existing.setCurrentCompany(dto.getCurrentCompany());
        existing.setLastJobs(dto.getLastJobs());
        existing.setCareerObjective(dto.getCareerObjective());
        existing.setExperience(dto.getExperience());
        existing.setEducationLevel(dto.getEducationLevel());
        // Amplie o update conforme o DTO crescer
        return candidateRepository.save(existing);
    }

    public void deleteCandidateProfile(Long id) {
        Optional<CandidateProfile> candidate = candidateRepository.findById(id);
        if(candidate.isPresent()) {
            candidateRepository.deleteById(id);
        }
        else
        {
            throw new UserNotFoundException("Perfil de candidato não encontrado para o ID fornecido");
        }

    }

    public void applyJobs(Long id, CandidateProfileDTO dto) throws Exception {
        Optional<Job> jobOptional = this.jobRepository.findById(id);
        if(jobOptional.isEmpty())
        {
            throw new UserNotFoundException("Não foi encontrada a vaga que você informou com este ID, por favor tente novamente ");
        }
        Optional<CandidateProfile> candidateEncontrado = candidateRepository.findById(id);
        if(candidateEncontrado.isEmpty())
        {
            throw new UserNotFoundException("Perfil de candidato não encontrado para o ID fornecido");
        }
        JobApplication jobApplication = new JobApplication();
        jobApplication.setCandidate(candidateEncontrado.get());
        jobApplication.setJob(jobOptional.get());
        jobOptional.get().setApplications(jobApplication);
        this.jobRepository.save(jobOptional.get());
        this.kafka.sendApplication(dto,"applications-submitted");

    }
}
