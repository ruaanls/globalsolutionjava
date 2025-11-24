package br.com.fiap.globalsolution.mapper;

import br.com.fiap.globalsolution.DTO.JobDTO;
import br.com.fiap.globalsolution.entity.Job;
import org.springframework.stereotype.Component;

@Component
public class JobMapper
{
    public Job toJob(JobDTO dto) {
        Job job = new Job();
        job.setJobTitle(dto.getJobTitle());
        job.setSeniority(dto.getSeniority());
        job.setCareerFocusArea(dto.getCareerFocusArea());
        job.setDepartment(dto.getDepartment());
        job.setLocationState(dto.getLocationState());
        job.setLocationCity(dto.getLocationCity());
        job.setWorkEnvironment(dto.getWorkEnvironment());
        job.setEmploymentType(dto.getEmploymentType());
        job.setWorkloadHoursPerWeek(dto.getWorkloadHoursPerWeek());
        job.setContractDuration(dto.getContractDuration());
        job.setSalaryRangeMin(dto.getSalaryRangeMin());
        job.setSalaryRangeMax(dto.getSalaryRangeMax());
        job.setSalaryCurrency(dto.getSalaryCurrency());
        job.setBenefits(dto.getBenefits());
        job.setJobDescription(dto.getJobDescription());
        job.setResponsibilities(dto.getResponsibilities());
        job.setMustHaveSkills(dto.getMustHaveSkills());
        job.setNiceToHaveSkills(dto.getNiceToHaveSkills());
        job.setMustHaveSoftSkills(dto.getMustHaveSoftSkills());
        job.setRequiredExperienceYearsMin(dto.getRequiredExperienceYearsMin());
        job.setRequiredExperienceYearsMax(dto.getRequiredExperienceYearsMax());
        job.setRequiredEducationLevel(dto.getRequiredEducationLevel());
        job.setRequiredLanguages(dto.getRequiredLanguages());
        job.setSubmittedAt(dto.getSubmittedAt());
        job.setFormMode(dto.getForm_mode());
        return job;
    }

    public JobDTO toDTO(Job job) {
        JobDTO dto = new JobDTO(
            job.getJobTitle(),
            job.getSeniority(),
            job.getCareerFocusArea(),
            job.getDepartment(),
            job.getLocationState(),
            job.getLocationCity(),
            job.getWorkEnvironment(),
            job.getEmploymentType(),
            job.getWorkloadHoursPerWeek(),
            job.getContractDuration(),
            job.getSalaryRangeMin(),
            job.getSalaryRangeMax(),
            job.getSalaryCurrency(),
            job.getBenefits(),
            job.getJobDescription(),
            job.getResponsibilities(),
            job.getMustHaveSkills(),
            job.getNiceToHaveSkills(),
            job.getMustHaveSoftSkills(),
            job.getRequiredExperienceYearsMin(),
            job.getRequiredExperienceYearsMax(),
            job.getRequiredEducationLevel(),
            job.getRequiredLanguages(),
            job.getSubmittedAt(),
            job.getFormMode()
        );
        return dto;
    }
}
