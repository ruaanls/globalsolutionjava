package br.com.fiap.globalsolution.service;

import br.com.fiap.globalsolution.DTO.JobDTO;
import br.com.fiap.globalsolution.exception.UserNotFoundException;
import br.com.fiap.globalsolution.mapper.JobMapper;
import br.com.fiap.globalsolution.entity.Job;

import br.com.fiap.globalsolution.repository.JobRepository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class JobService
{
    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private JobMapper jobMapper;

    public Job createJob(JobDTO jobDTO)
    {
        Job jobConverted = this.jobMapper.toJob(jobDTO);
        return this.jobRepository.save(jobConverted);
    }

    public Job getJobByID(Long id) throws Exception {
        Optional<Job> jobFind = this.jobRepository.findById(id);
        if(jobFind.isPresent())
        {
            return jobFind.get();
        }
        else
        {
            throw new UserNotFoundException("Vaga não encontrada para o ID fornecido");
        }
    }

    public Job updateJob(Long id, JobDTO jobDTO) throws Exception {
        Optional<Job> optionalJob = jobRepository.findById(id);
        if (optionalJob.isEmpty()) {
            throw new UserNotFoundException("Vaga não encontrada para o ID fornecido");
        }
        Job jobExistente = optionalJob.get();

        // Atualiza os campos usando o DTO (sem mexer no id)
        jobExistente.setJobTitle(jobDTO.getJobTitle());
        jobExistente.setSeniority(jobDTO.getSeniority());
        jobExistente.setCareerFocusArea(jobDTO.getCareerFocusArea());
        jobExistente.setDepartment(jobDTO.getDepartment());
        jobExistente.setLocationState(jobDTO.getLocationState());
        jobExistente.setLocationCity(jobDTO.getLocationCity());
        jobExistente.setWorkEnvironment(jobDTO.getWorkEnvironment());
        jobExistente.setEmploymentType(jobDTO.getEmploymentType());
        jobExistente.setWorkloadHoursPerWeek(jobDTO.getWorkloadHoursPerWeek());
        jobExistente.setContractDuration(jobDTO.getContractDuration());
        jobExistente.setSalaryRangeMin(jobDTO.getSalaryRangeMin());
        jobExistente.setSalaryRangeMax(jobDTO.getSalaryRangeMax());
        jobExistente.setSalaryCurrency(jobDTO.getSalaryCurrency());
        jobExistente.setBenefits(jobDTO.getBenefits());
        jobExistente.setJobDescription(jobDTO.getJobDescription());
        jobExistente.setResponsibilities(jobDTO.getResponsibilities());
        jobExistente.setMustHaveSkills(jobDTO.getMustHaveSkills());
        jobExistente.setNiceToHaveSkills(jobDTO.getNiceToHaveSkills());
        jobExistente.setMustHaveSoftSkills(jobDTO.getMustHaveSoftSkills());
        jobExistente.setRequiredExperienceYearsMin(jobDTO.getRequiredExperienceYearsMin());
        jobExistente.setRequiredExperienceYearsMax(jobDTO.getRequiredExperienceYearsMax());
        jobExistente.setRequiredEducationLevel(jobDTO.getRequiredEducationLevel());
        jobExistente.setRequiredLanguages(jobDTO.getRequiredLanguages());
        jobExistente.setSubmittedAt(jobDTO.getSubmittedAt());
        jobExistente.setFormMode(jobDTO.getForm_mode());

        return jobRepository.save(jobExistente);
    }

    public void deleteJobById(Long id)
    {
        Optional<Job> optionalJob = jobRepository.findById(id);
        if (optionalJob.isEmpty()) {
            throw new UserNotFoundException("Vaga não encontrada para o ID fornecido");
        }
        else
        {
            this.jobRepository.deleteById(id);
        }

    }

    public Page<JobDTO> getAllJobs(Pageable pageable, String jobTitle) {
        Page<Job> page = (jobTitle != null && !jobTitle.isEmpty()) ?
                jobRepository.findByJobTitleContaining(jobTitle, pageable) :
                jobRepository.findAll(pageable);
        return page.map(this.jobMapper::toDTO);
    }
}
