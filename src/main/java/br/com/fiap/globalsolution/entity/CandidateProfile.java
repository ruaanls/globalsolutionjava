package br.com.fiap.globalsolution.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "candidate_profile")
public class CandidateProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "uid_usuario", nullable = false, unique = true, columnDefinition = "NVARCHAR(MAX)")
    private String uidUsuario;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    @Column(name = "name", columnDefinition = "NVARCHAR(MAX)")
    private String name = "";

    @Column(name = "email", columnDefinition = "NVARCHAR(MAX)")
    private String email = "";

    @Column(name = "state", columnDefinition = "NVARCHAR(MAX)")
    private String state = "";

    @Column(name = "city", columnDefinition = "NVARCHAR(MAX)")
    private String city = "";

    @Column(name = "age", columnDefinition = "NVARCHAR(MAX)")
    private String age = "";

    @Column(name = "current_position", columnDefinition = "NVARCHAR(MAX)")
    private String currentPosition = "";

    @Column(name = "current_company", columnDefinition = "NVARCHAR(MAX)")
    private String currentCompany = "";

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "last_jobs", columnDefinition = "NVARCHAR(MAX)")
    private List<Object> lastJobs = new ArrayList<>();

    @Column(name = "career_objective", columnDefinition = "NVARCHAR(MAX)")
    private String careerObjective = "";

    @Column(name = "experience", columnDefinition = "NVARCHAR(MAX)")
    private String experience = "";

    @Column(name = "education_level", columnDefinition = "NVARCHAR(MAX)")
    private String educationLevel = "";

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "courses", columnDefinition = "NVARCHAR(MAX)")
    private List<Object> courses = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "certifications", columnDefinition = "NVARCHAR(MAX)")
    private List<Object> certifications = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "skills", columnDefinition = "NVARCHAR(MAX)")
    private List<Object> skills = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "languages", columnDefinition = "NVARCHAR(MAX)")
    private List<Object> languages = new ArrayList<>();

    @Column(name = "personality", columnDefinition = "NVARCHAR(MAX)")
    private String personality = "";

    @Column(name = "work_style", columnDefinition = "NVARCHAR(MAX)")
    private String workStyle = "";

    @Column(name = "leadership_style", columnDefinition = "NVARCHAR(MAX)")
    private String leadershipStyle = "";

    @Column(name = "communication_style", columnDefinition = "NVARCHAR(MAX)")
    private String communicationStyle = "";

    @Column(name = "problem_solving_approach", columnDefinition = "NVARCHAR(MAX)")
    private String problemSolvingApproach = "";

    @Column(name = "motivation_drivers", columnDefinition = "NVARCHAR(MAX)")
    private String motivationDrivers = "";

    @Column(name = "career_focus_area", columnDefinition = "NVARCHAR(MAX)")
    private String careerFocusArea = "";

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "industry_experience", columnDefinition = "NVARCHAR(MAX)")
    private List<Object> industryExperience = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "tools_and_technologies", columnDefinition = "NVARCHAR(MAX)")
    private List<Object> toolsAndTechnologies = new ArrayList<>();

    @Column(name = "management_experience", columnDefinition = "NVARCHAR(MAX)")
    private String managementExperience = "";

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "project_types", columnDefinition = "NVARCHAR(MAX)")
    private List<Object> projectTypes = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "achievement_highlights", columnDefinition = "NVARCHAR(MAX)")
    private List<Object> achievementHighlights = new ArrayList<>();

    @Column(name = "cultural_fit", columnDefinition = "NVARCHAR(MAX)")
    private String culturalFit = "";

    @Column(name = "learning_mindset", columnDefinition = "NVARCHAR(MAX)")
    private String learningMindset = "";

    @Column(name = "adaptability", columnDefinition = "NVARCHAR(MAX)")
    private String adaptability = "";

    @Column(name = "collaboration_level", columnDefinition = "NVARCHAR(MAX)")
    private String collaborationLevel = "";

    @Column(name = "innovation_profile", columnDefinition = "NVARCHAR(MAX)")
    private String innovationProfile = "";

    @Column(name = "seniority", columnDefinition = "NVARCHAR(MAX)")
    private String seniority = "";

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "desired_roles", columnDefinition = "NVARCHAR(MAX)")
    private List<Object> desiredRoles = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "employment_type_preference", columnDefinition = "NVARCHAR(MAX)")
    private List<Object> employmentTypePreference = new ArrayList<>();

    @Column(name = "desired_salary", columnDefinition = "NVARCHAR(MAX)")
    private String desiredSalary = "";

    @Column(name = "availability_notice", columnDefinition = "NVARCHAR(MAX)")
    private String availabilityNotice = "";

    @Column(name = "work_environment_preference", columnDefinition = "NVARCHAR(MAX)")
    private String workEnvironmentPreference = "";

    @Column(name = "relocation_preference", columnDefinition = "NVARCHAR(MAX)")
    private String relocationPreference = "";

    @Column(name = "travel_availability", columnDefinition = "NVARCHAR(MAX)")
    private String travelAvailability = "";

    @Column(name = "linkedin", columnDefinition = "NVARCHAR(MAX)")
    private String linkedin = "";

    @Column(name = "github", columnDefinition = "NVARCHAR(MAX)")
    private String github = "";

    @Column(name = "portfolio", columnDefinition = "NVARCHAR(MAX)")
    private String portfolio = "";

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "tags", columnDefinition = "NVARCHAR(MAX)")
    private List<Object> tags = new ArrayList<>();

    @Column(name = "time_zone", columnDefinition = "NVARCHAR(MAX)")
    private String timeZone = "";

    @Column(name = "updated_at")
    private ZonedDateTime updatedAt;

    @OneToMany(mappedBy = "candidate", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<JobApplication> applications = new HashSet<>();

    public CandidateProfile(Long id, String uidUsuario, User user, String name, String email, String state, String city, String age, String currentPosition, String currentCompany, List<Object> lastJobs, String careerObjective, String experience, String educationLevel, List<Object> courses, List<Object> certifications, List<Object> skills, List<Object> languages, String personality, String workStyle, String leadershipStyle, String communicationStyle, String problemSolvingApproach, String motivationDrivers, String careerFocusArea, List<Object> industryExperience, List<Object> toolsAndTechnologies, String managementExperience, List<Object> projectTypes, List<Object> achievementHighlights, String culturalFit, String learningMindset, String adaptability, String collaborationLevel, String innovationProfile, String seniority, List<Object> desiredRoles, List<Object> employmentTypePreference, String desiredSalary, String availabilityNotice, String workEnvironmentPreference, String relocationPreference, String travelAvailability, String linkedin, String github, String portfolio, List<Object> tags, String timeZone, ZonedDateTime updatedAt, Set<JobApplication> applications) {
        this.id = id;
        this.uidUsuario = uidUsuario;
        this.user = user;
        this.name = name;
        this.email = email;
        this.state = state;
        this.city = city;
        this.age = age;
        this.currentPosition = currentPosition;
        this.currentCompany = currentCompany;
        this.lastJobs = lastJobs;
        this.careerObjective = careerObjective;
        this.experience = experience;
        this.educationLevel = educationLevel;
        this.courses = courses;
        this.certifications = certifications;
        this.skills = skills;
        this.languages = languages;
        this.personality = personality;
        this.workStyle = workStyle;
        this.leadershipStyle = leadershipStyle;
        this.communicationStyle = communicationStyle;
        this.problemSolvingApproach = problemSolvingApproach;
        this.motivationDrivers = motivationDrivers;
        this.careerFocusArea = careerFocusArea;
        this.industryExperience = industryExperience;
        this.toolsAndTechnologies = toolsAndTechnologies;
        this.managementExperience = managementExperience;
        this.projectTypes = projectTypes;
        this.achievementHighlights = achievementHighlights;
        this.culturalFit = culturalFit;
        this.learningMindset = learningMindset;
        this.adaptability = adaptability;
        this.collaborationLevel = collaborationLevel;
        this.innovationProfile = innovationProfile;
        this.seniority = seniority;
        this.desiredRoles = desiredRoles;
        this.employmentTypePreference = employmentTypePreference;
        this.desiredSalary = desiredSalary;
        this.availabilityNotice = availabilityNotice;
        this.workEnvironmentPreference = workEnvironmentPreference;
        this.relocationPreference = relocationPreference;
        this.travelAvailability = travelAvailability;
        this.linkedin = linkedin;
        this.github = github;
        this.portfolio = portfolio;
        this.tags = tags;
        this.timeZone = timeZone;
        this.updatedAt = updatedAt;
        this.applications = applications;
    }

    public CandidateProfile() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUidUsuario() {
        return uidUsuario;
    }

    public void setUidUsuario(String uidUsuario) {
        this.uidUsuario = uidUsuario;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getCurrentPosition() {
        return currentPosition;
    }

    public void setCurrentPosition(String currentPosition) {
        this.currentPosition = currentPosition;
    }

    public String getCurrentCompany() {
        return currentCompany;
    }

    public void setCurrentCompany(String currentCompany) {
        this.currentCompany = currentCompany;
    }

    public List<Object> getLastJobs() {
        return lastJobs;
    }

    public void setLastJobs(List<Object> lastJobs) {
        this.lastJobs = lastJobs;
    }

    public String getCareerObjective() {
        return careerObjective;
    }

    public void setCareerObjective(String careerObjective) {
        this.careerObjective = careerObjective;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getEducationLevel() {
        return educationLevel;
    }

    public void setEducationLevel(String educationLevel) {
        this.educationLevel = educationLevel;
    }

    public List<Object> getCourses() {
        return courses;
    }

    public void setCourses(List<Object> courses) {
        this.courses = courses;
    }

    public List<Object> getCertifications() {
        return certifications;
    }

    public void setCertifications(List<Object> certifications) {
        this.certifications = certifications;
    }

    public List<Object> getSkills() {
        return skills;
    }

    public void setSkills(List<Object> skills) {
        this.skills = skills;
    }

    public List<Object> getLanguages() {
        return languages;
    }

    public void setLanguages(List<Object> languages) {
        this.languages = languages;
    }

    public String getPersonality() {
        return personality;
    }

    public void setPersonality(String personality) {
        this.personality = personality;
    }

    public String getWorkStyle() {
        return workStyle;
    }

    public void setWorkStyle(String workStyle) {
        this.workStyle = workStyle;
    }

    public String getLeadershipStyle() {
        return leadershipStyle;
    }

    public void setLeadershipStyle(String leadershipStyle) {
        this.leadershipStyle = leadershipStyle;
    }

    public String getCommunicationStyle() {
        return communicationStyle;
    }

    public void setCommunicationStyle(String communicationStyle) {
        this.communicationStyle = communicationStyle;
    }

    public String getProblemSolvingApproach() {
        return problemSolvingApproach;
    }

    public void setProblemSolvingApproach(String problemSolvingApproach) {
        this.problemSolvingApproach = problemSolvingApproach;
    }

    public String getMotivationDrivers() {
        return motivationDrivers;
    }

    public void setMotivationDrivers(String motivationDrivers) {
        this.motivationDrivers = motivationDrivers;
    }

    public String getCareerFocusArea() {
        return careerFocusArea;
    }

    public void setCareerFocusArea(String careerFocusArea) {
        this.careerFocusArea = careerFocusArea;
    }

    public List<Object> getIndustryExperience() {
        return industryExperience;
    }

    public void setIndustryExperience(List<Object> industryExperience) {
        this.industryExperience = industryExperience;
    }

    public List<Object> getToolsAndTechnologies() {
        return toolsAndTechnologies;
    }

    public void setToolsAndTechnologies(List<Object> toolsAndTechnologies) {
        this.toolsAndTechnologies = toolsAndTechnologies;
    }

    public String getManagementExperience() {
        return managementExperience;
    }

    public void setManagementExperience(String managementExperience) {
        this.managementExperience = managementExperience;
    }

    public List<Object> getProjectTypes() {
        return projectTypes;
    }

    public void setProjectTypes(List<Object> projectTypes) {
        this.projectTypes = projectTypes;
    }

    public List<Object> getAchievementHighlights() {
        return achievementHighlights;
    }

    public void setAchievementHighlights(List<Object> achievementHighlights) {
        this.achievementHighlights = achievementHighlights;
    }

    public String getCulturalFit() {
        return culturalFit;
    }

    public void setCulturalFit(String culturalFit) {
        this.culturalFit = culturalFit;
    }

    public String getLearningMindset() {
        return learningMindset;
    }

    public void setLearningMindset(String learningMindset) {
        this.learningMindset = learningMindset;
    }

    public String getAdaptability() {
        return adaptability;
    }

    public void setAdaptability(String adaptability) {
        this.adaptability = adaptability;
    }

    public String getCollaborationLevel() {
        return collaborationLevel;
    }

    public void setCollaborationLevel(String collaborationLevel) {
        this.collaborationLevel = collaborationLevel;
    }

    public String getInnovationProfile() {
        return innovationProfile;
    }

    public void setInnovationProfile(String innovationProfile) {
        this.innovationProfile = innovationProfile;
    }

    public String getSeniority() {
        return seniority;
    }

    public void setSeniority(String seniority) {
        this.seniority = seniority;
    }

    public List<Object> getDesiredRoles() {
        return desiredRoles;
    }

    public void setDesiredRoles(List<Object> desiredRoles) {
        this.desiredRoles = desiredRoles;
    }

    public List<Object> getEmploymentTypePreference() {
        return employmentTypePreference;
    }

    public void setEmploymentTypePreference(List<Object> employmentTypePreference) {
        this.employmentTypePreference = employmentTypePreference;
    }

    public String getDesiredSalary() {
        return desiredSalary;
    }

    public void setDesiredSalary(String desiredSalary) {
        this.desiredSalary = desiredSalary;
    }

    public String getAvailabilityNotice() {
        return availabilityNotice;
    }

    public void setAvailabilityNotice(String availabilityNotice) {
        this.availabilityNotice = availabilityNotice;
    }

    public String getWorkEnvironmentPreference() {
        return workEnvironmentPreference;
    }

    public void setWorkEnvironmentPreference(String workEnvironmentPreference) {
        this.workEnvironmentPreference = workEnvironmentPreference;
    }

    public String getRelocationPreference() {
        return relocationPreference;
    }

    public void setRelocationPreference(String relocationPreference) {
        this.relocationPreference = relocationPreference;
    }

    public String getTravelAvailability() {
        return travelAvailability;
    }

    public void setTravelAvailability(String travelAvailability) {
        this.travelAvailability = travelAvailability;
    }

    public String getLinkedin() {
        return linkedin;
    }

    public void setLinkedin(String linkedin) {
        this.linkedin = linkedin;
    }

    public String getGithub() {
        return github;
    }

    public void setGithub(String github) {
        this.github = github;
    }

    public String getPortfolio() {
        return portfolio;
    }

    public void setPortfolio(String portfolio) {
        this.portfolio = portfolio;
    }

    public List<Object> getTags() {
        return tags;
    }

    public void setTags(List<Object> tags) {
        this.tags = tags;
    }

    public String getTimeZone() {
        return timeZone;
    }

    public void setTimeZone(String timeZone) {
        this.timeZone = timeZone;
    }

    public ZonedDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(ZonedDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Set<JobApplication> getApplications() {
        return applications;
    }

    public void setApplications(Set<JobApplication> applications) {
        this.applications = applications;
    }
}
