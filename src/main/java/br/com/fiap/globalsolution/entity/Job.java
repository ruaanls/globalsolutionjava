package br.com.fiap.globalsolution.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "job_title", nullable = false, columnDefinition = "NVARCHAR(MAX)")
    private String jobTitle;

    @Column(name = "seniority", columnDefinition = "NVARCHAR(MAX)")
    private String seniority;

    @Column(name = "career_focus_area", columnDefinition = "NVARCHAR(MAX)")
    private String careerFocusArea;

    @Column(name = "department", columnDefinition = "NVARCHAR(MAX)")
    private String department;

    @Column(name = "location_state", columnDefinition = "NVARCHAR(MAX)")
    private String locationState;

    @Column(name = "location_city", columnDefinition = "NVARCHAR(MAX)")
    private String locationCity;

    @Column(name = "work_environment", columnDefinition = "NVARCHAR(MAX)")
    private String workEnvironment;

    @Column(name = "employment_type", columnDefinition = "NVARCHAR(MAX)")
    private String employmentType;

    @Column(name = "workload_hours_per_week", columnDefinition = "NVARCHAR(MAX)")
    private String workloadHoursPerWeek;

    @Column(name = "contract_duration", columnDefinition = "NVARCHAR(MAX)")
    private String contractDuration;

    @Column(name = "salary_range_min", precision = 18, scale = 2)
    private BigDecimal salaryRangeMin;

    @Column(name = "salary_range_max", precision = 18, scale = 2)
    private BigDecimal salaryRangeMax;

    @Column(name = "salary_currency", columnDefinition = "NVARCHAR(MAX)")
    private String salaryCurrency;

    @Column(name = "benefits", columnDefinition = "NVARCHAR(MAX)")
    private String benefits;

    @Column(name = "job_description", columnDefinition = "NVARCHAR(MAX)")
    private String jobDescription;

    @Column(name = "responsibilities", columnDefinition = "NVARCHAR(MAX)")
    private String responsibilities;

    @Column(name = "must_have_skills", columnDefinition = "NVARCHAR(MAX)")
    private String mustHaveSkills;

    @Column(name = "nice_to_have_skills", columnDefinition = "NVARCHAR(MAX)")
    private String niceToHaveSkills;

    @Column(name = "must_have_soft_skills", columnDefinition = "NVARCHAR(MAX)")
    private String mustHaveSoftSkills;

    @Column(name = "required_experience_years_min")
    private Integer requiredExperienceYearsMin;

    @Column(name = "required_experience_years_max")
    private Integer requiredExperienceYearsMax;

    @Column(name = "required_education_level", columnDefinition = "NVARCHAR(MAX)")
    private String requiredEducationLevel;

    @Column(name = "required_languages", columnDefinition = "NVARCHAR(MAX)")
    private String requiredLanguages;

    @Column(name = "submittedAt", columnDefinition = "NVARCHAR(MAX)")
    private String submittedAt;

    @Column(name = "formMode", columnDefinition = "NVARCHAR(MAX)")
    private String formMode;

    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<JobApplication> applications = new ArrayList<>();


    public Job() {
    }

    public Job(Long id, String jobTitle, String seniority, String careerFocusArea, String department, String locationState, String locationCity, String workEnvironment, String employmentType, String workloadHoursPerWeek, String contractDuration, BigDecimal salaryRangeMin, BigDecimal salaryRangeMax, String salaryCurrency, String benefits, String jobDescription, String responsibilities, String mustHaveSkills, String niceToHaveSkills, String mustHaveSoftSkills, Integer requiredExperienceYearsMin, Integer requiredExperienceYearsMax, String requiredEducationLevel, String requiredLanguages, String submittedAt, String formMode, ArrayList<JobApplication> applications) {
        this.id = id;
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
        this.formMode = formMode;
        this.applications = applications;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getFormMode() {
        return formMode;
    }

    public void setFormMode(String formMode) {
        this.formMode = formMode;
    }

    public List<JobApplication> getApplications() {
        return applications;
    }

    public void setApplications(JobApplication applications) {
        this.applications.add(applications);
    }
}