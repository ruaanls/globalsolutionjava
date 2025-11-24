package br.com.fiap.globalsolution.service;

import br.com.fiap.globalsolution.DTO.CandidateProfileDTO;
import br.com.fiap.globalsolution.entity.CandidateProfile;
import br.com.fiap.globalsolution.mapper.CandidateProfileMapper;
import br.com.fiap.globalsolution.repository.CandidateRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class CandidateServiceTest {
    @Mock
    private CandidateRepository candidateRepository;
    @Mock
    private CandidateProfileMapper candidateProfileMapper;
    @InjectMocks
    private CandidateService candidateService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateCandidateProfile() {
        CandidateProfileDTO dto = new CandidateProfileDTO();
        CandidateProfile profile = new CandidateProfile();
        when(candidateProfileMapper.toEntity(dto)).thenReturn(profile);
        when(candidateRepository.save(profile)).thenReturn(profile);
        CandidateProfile result = candidateService.createCandidateProfile(dto);
        Assertions.assertNotNull(result);
        verify(candidateRepository, times(1)).save(profile);
    }

    @Test
    void testGetCandidateProfileById_found() throws Exception {
        CandidateProfile profile = new CandidateProfile();
        when(candidateRepository.findById(1L)).thenReturn(Optional.of(profile));
        CandidateProfile result = candidateService.getCandidateProfileById(1L);
        Assertions.assertNotNull(result);
        verify(candidateRepository, times(1)).findById(1L);
    }

    @Test
    void testGetCandidateProfileById_notFound() {
        when(candidateRepository.findById(99L)).thenReturn(Optional.empty());
        Exception ex = Assertions.assertThrows(Exception.class, () -> candidateService.getCandidateProfileById(99L));
        Assertions.assertEquals("Perfil de candidato não encontrado para o ID fornecido", ex.getMessage());
    }
}

