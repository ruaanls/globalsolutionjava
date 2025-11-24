package br.com.fiap.globalsolution.service;

import br.com.fiap.globalsolution.DTO.JobDTO;
import br.com.fiap.globalsolution.entity.Job;
import br.com.fiap.globalsolution.mapper.JobMapper;
import br.com.fiap.globalsolution.repository.JobRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.mockito.Mockito.*;

public class JobServiceTest {
    @Mock
    private JobRepository jobRepository;
    @Mock
    private JobMapper jobMapper;
    @InjectMocks
    private JobService jobService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateJob() {
        JobDTO jobDTO = new JobDTO();
        Job job = new Job();
        when(jobMapper.toJob(jobDTO)).thenReturn(job);
        when(jobRepository.save(job)).thenReturn(job);
        Job result = jobService.createJob(jobDTO);
        Assertions.assertNotNull(result);
        verify(jobRepository, times(1)).save(job);
    }

    @Test
    void testGetJobByID_found() throws Exception {
        Job job = new Job();
        when(jobRepository.findById(1L)).thenReturn(Optional.of(job));
        Job result = jobService.getJobByID(1L);
        Assertions.assertNotNull(result);
        verify(jobRepository, times(1)).findById(1L);
    }


}

