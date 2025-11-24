package br.com.fiap.globalsolution.DTO;

import java.math.BigDecimal;

public class JobDTO
{


    private String jobTitle;


    private String seniority;


    private String careerFocusArea;


    private String department;


    private String locationState;


    private String locationCity;


    private String workEnvironment;


    private String employmentType;


    private String workloadHoursPerWeek;


    private String contractDuration;


    private BigDecimal salaryRangeMin;


    private BigDecimal salaryRangeMax;


    private String salaryCurrency;


    private String benefits;


    private String jobDescription;


    private String responsibilities;


    private String mustHaveSkills;


    private String niceToHaveSkills;


    private String mustHaveSoftSkills;


    private Integer requiredExperienceYearsMin;


    private Integer requiredExperienceYearsMax;


    private String requiredEducationLevel;


    private String requiredLanguages;


    private String submittedAt;


    private String form_mode;

    public JobDTO(String jobTitle, String seniority, String careerFocusArea, String department, String locationState, String locationCity, String workEnvironment, String employmentType, String workloadHoursPerWeek, String contractDuration, BigDecimal salaryRangeMin, BigDecimal salaryRangeMax, String salaryCurrency, String benefits, String jobDescription, String responsibilities, String mustHaveSkills, String niceToHaveSkills, String mustHaveSoftSkills, Integer requiredExperienceYearsMin, Integer requiredExperienceYearsMax, String requiredEducationLevel, String requiredLanguages, String submittedAt, String form_mode) {
        this.jobTitle = jobTitle;
        this.seniority = seniority;
        this.careerFocusArea = careerFocusArea;
        this.department = department;
        this.locationState = locationState;
        this.locationCity = locationCity;
        this.workEnvironment = workEnvironment;
        this.employmentType = employmentType;
        this.workloadHoursPerWeek = workloadHoursPerWeek;
        this.contractDuration = contractDuration;
        this.salaryRangeMin = salaryRangeMin;
        this.salaryRangeMax = salaryRangeMax;
        this.salaryCurrency = salaryCurrency;
        this.benefits = benefits;
        this.jobDescription = jobDescription;
        this.responsibilities = responsibilities;
        this.mustHaveSkills = mustHaveSkills;
        this.niceToHaveSkills = niceToHaveSkills;
        this.mustHaveSoftSkills = mustHaveSoftSkills;
        this.requiredExperienceYearsMin = requiredExperienceYearsMin;
        this.requiredExperienceYearsMax = requiredExperienceYearsMax;
        this.requiredEducationLevel = requiredEducationLevel;
        this.requiredLanguages = requiredLanguages;
        this.submittedAt = submittedAt;
        this.form_mode = form_mode;
    }

    public JobDTO() {
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getSeniority() {
        return seniority;
    }

    public void setSeniority(String seniority) {
        this.seniority = seniority;
    }

    public String getCareerFocusArea() {
        return careerFocusArea;
    }

    public void setCareerFocusArea(String careerFocusArea) {
        this.careerFocusArea = careerFocusArea;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getLocationState() {
        return locationState;
    }

    public void setLocationState(String locationState) {
        this.locationState = locationState;
    }

    public String getLocationCity() {
        return locationCity;
    }

    public void setLocationCity(String locationCity) {
        this.locationCity = locationCity;
    }

    public String getWorkEnvironment() {
        return workEnvironment;
    }

    public void setWorkEnvironment(String workEnvironment) {
        this.workEnvironment = workEnvironment;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }

    public String getWorkloadHoursPerWeek() {
        return workloadHoursPerWeek;
    }

    public void setWorkloadHoursPerWeek(String workloadHoursPerWeek) {
        this.workloadHoursPerWeek = workloadHoursPerWeek;
    }

    public String getContractDuration() {
        return contractDuration;
    }

    public void setContractDuration(String contractDuration) {
        this.contractDuration = contractDuration;
    }

    public BigDecimal getSalaryRangeMin() {
        return salaryRangeMin;
    }

    public void setSalaryRangeMin(BigDecimal salaryRangeMin) {
        this.salaryRangeMin = salaryRangeMin;
    }

    public BigDecimal getSalaryRangeMax() {
        return salaryRangeMax;
    }

    public void setSalaryRangeMax(BigDecimal salaryRangeMax) {
        this.salaryRangeMax = salaryRangeMax;
    }

    public String getSalaryCurrency() {
        return salaryCurrency;
    }

    public void setSalaryCurrency(String salaryCurrency) {
        this.salaryCurrency = salaryCurrency;
    }

    public String getBenefits() {
        return benefits;
    }

    public void setBenefits(String benefits) {
        this.benefits = benefits;
    }

    public String getJobDescription() {
        return jobDescription;
    }

    public void setJobDescription(String jobDescription) {
        this.jobDescription = jobDescription;
    }

    public String getResponsibilities() {
        return responsibilities;
    }

    public void setResponsibilities(String responsibilities) {
        this.responsibilities = responsibilities;
    }

    public String getMustHaveSkills() {
        return mustHaveSkills;
    }

    public void setMustHaveSkills(String mustHaveSkills) {
        this.mustHaveSkills = mustHaveSkills;
    }

    public String getNiceToHaveSkills() {
        return niceToHaveSkills;
    }

    public void setNiceToHaveSkills(String niceToHaveSkills) {
        this.niceToHaveSkills = niceToHaveSkills;
    }

    public String getMustHaveSoftSkills() {
        return mustHaveSoftSkills;
    }

    public void setMustHaveSoftSkills(String mustHaveSoftSkills) {
        this.mustHaveSoftSkills = mustHaveSoftSkills;
    }

    public Integer getRequiredExperienceYearsMin() {
        return requiredExperienceYearsMin;
    }

    public void setRequiredExperienceYearsMin(Integer requiredExperienceYearsMin) {
        this.requiredExperienceYearsMin = requiredExperienceYearsMin;
    }

    public Integer getRequiredExperienceYearsMax() {
        return requiredExperienceYearsMax;
    }

    public void setRequiredExperienceYearsMax(Integer requiredExperienceYearsMax) {
        this.requiredExperienceYearsMax = requiredExperienceYearsMax;
    }

    public String getRequiredEducationLevel() {
        return requiredEducationLevel;
    }

    public void setRequiredEducationLevel(String requiredEducationLevel) {
        this.requiredEducationLevel = requiredEducationLevel;
    }

    public String getRequiredLanguages() {
        return requiredLanguages;
    }

    public void setRequiredLanguages(String requiredLanguages) {
        this.requiredLanguages = requiredLanguages;
    }

    public String getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(String submittedAt) {
        this.submittedAt = submittedAt;
    }

    public String getForm_mode() {
        return form_mode;
    }

    public void setForm_mode(String form_mode) {
        this.form_mode = form_mode;
    }


}



