package br.com.fiap.globalsolution.DTO;

import java.time.ZonedDateTime;
import java.util.List;

public class CandidateProfileDTO {
    private String uidUsuario;
    private String name;
    private String email;
    private String state;
    private String city;
    private String age;
    private String currentPosition;
    private String currentCompany;
    private List<Object> lastJobs;
    private String careerObjective;
    private String experience;
    private String educationLevel;
    private List<Object> courses;
    private List<Object> certifications;
    private List<Object> skills;
    private List<Object> languages;
    private String personality;
    private String workStyle;
    private String leadershipStyle;
    private String communicationStyle;
    private String problemSolvingApproach;
    private String motivationDrivers;
    private String careerFocusArea;
    private List<Object> industryExperience;
    private List<Object> toolsAndTechnologies;
    private String managementExperience;
    private List<Object> projectTypes;
    private List<Object> achievementHighlights;
    private String culturalFit;
    private String learningMindset;
    private String adaptability;
    private String collaborationLevel;
    private String innovationProfile;
    private String seniority;
    private List<Object> desiredRoles;
    private List<Object> employmentTypePreference;
    private String desiredSalary;
    private String availabilityNotice;
    private String workEnvironmentPreference;
    private String relocationPreference;
    private String travelAvailability;
    private String linkedin;
    private String github;
    private String portfolio;
    private List<Object> tags;
    private String timeZone;
    private ZonedDateTime updatedAt;

    public CandidateProfileDTO() {}

    // Construtor completo removido para deixar só default neste exemplo por tamanho
    // Getters e Setters para todos os campos
    // (abaixo segue o padrão para alguns campos, repita para os demais)
    public String getUidUsuario() { return uidUsuario; }
    public void setUidUsuario(String uidUsuario) { this.uidUsuario = uidUsuario; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getAge() { return age; }
    public void setAge(String age) { this.age = age; }
    public String getCurrentPosition() { return currentPosition; }
    public void setCurrentPosition(String currentPosition) { this.currentPosition = currentPosition; }
    public String getCurrentCompany() { return currentCompany; }
    public void setCurrentCompany(String currentCompany) { this.currentCompany = currentCompany; }
    public List<Object> getLastJobs() { return lastJobs; }
    public void setLastJobs(List<Object> lastJobs) { this.lastJobs = lastJobs; }
    public String getCareerObjective() { return careerObjective; }
    public void setCareerObjective(String careerObjective) { this.careerObjective = careerObjective; }
    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }
    public String getEducationLevel() { return educationLevel; }
    public void setEducationLevel(String educationLevel) { this.educationLevel = educationLevel; }
    public List<Object> getCourses() { return courses; }
    public void setCourses(List<Object> courses) { this.courses = courses; }
    public List<Object> getCertifications() { return certifications; }
    public void setCertifications(List<Object> certifications) { this.certifications = certifications; }
    public List<Object> getSkills() { return skills; }
    public void setSkills(List<Object> skills) { this.skills = skills; }
    public List<Object> getLanguages() { return languages; }
    public void setLanguages(List<Object> languages) { this.languages = languages; }
    public String getPersonality() { return personality; }
    public void setPersonality(String personality) { this.personality = personality; }
    public String getWorkStyle() { return workStyle; }
    public void setWorkStyle(String workStyle) { this.workStyle = workStyle; }
    public String getLeadershipStyle() { return leadershipStyle; }
    public void setLeadershipStyle(String leadershipStyle) { this.leadershipStyle = leadershipStyle; }
    public String getCommunicationStyle() { return communicationStyle; }
    public void setCommunicationStyle(String communicationStyle) { this.communicationStyle = communicationStyle; }
    public String getProblemSolvingApproach() { return problemSolvingApproach; }
    public void setProblemSolvingApproach(String problemSolvingApproach) { this.problemSolvingApproach = problemSolvingApproach; }
    public String getMotivationDrivers() { return motivationDrivers; }
    public void setMotivationDrivers(String motivationDrivers) { this.motivationDrivers = motivationDrivers; }
    public String getCareerFocusArea() { return careerFocusArea; }
    public void setCareerFocusArea(String careerFocusArea) { this.careerFocusArea = careerFocusArea; }
    public List<Object> getIndustryExperience() { return industryExperience; }
    public void setIndustryExperience(List<Object> industryExperience) { this.industryExperience = industryExperience; }
    public List<Object> getToolsAndTechnologies() { return toolsAndTechnologies; }
    public void setToolsAndTechnologies(List<Object> toolsAndTechnologies) { this.toolsAndTechnologies = toolsAndTechnologies; }
    public String getManagementExperience() { return managementExperience; }
    public void setManagementExperience(String managementExperience) { this.managementExperience = managementExperience; }
    public List<Object> getProjectTypes() { return projectTypes; }
    public void setProjectTypes(List<Object> projectTypes) { this.projectTypes = projectTypes; }
    public List<Object> getAchievementHighlights() { return achievementHighlights; }
    public void setAchievementHighlights(List<Object> achievementHighlights) { this.achievementHighlights = achievementHighlights; }
    public String getCulturalFit() { return culturalFit; }
    public void setCulturalFit(String culturalFit) { this.culturalFit = culturalFit; }
    public String getLearningMindset() { return learningMindset; }
    public void setLearningMindset(String learningMindset) { this.learningMindset = learningMindset; }
    public String getAdaptability() { return adaptability; }
    public void setAdaptability(String adaptability) { this.adaptability = adaptability; }
    public String getCollaborationLevel() { return collaborationLevel; }
    public void setCollaborationLevel(String collaborationLevel) { this.collaborationLevel = collaborationLevel; }
    public String getInnovationProfile() { return innovationProfile; }
    public void setInnovationProfile(String innovationProfile) { this.innovationProfile = innovationProfile; }
    public String getSeniority() { return seniority; }
    public void setSeniority(String seniority) { this.seniority = seniority; }
    public List<Object> getDesiredRoles() { return desiredRoles; }
    public void setDesiredRoles(List<Object> desiredRoles) { this.desiredRoles = desiredRoles; }
    public List<Object> getEmploymentTypePreference() { return employmentTypePreference; }
    public void setEmploymentTypePreference(List<Object> employmentTypePreference) { this.employmentTypePreference = employmentTypePreference; }
    public String getDesiredSalary() { return desiredSalary; }
    public void setDesiredSalary(String desiredSalary) { this.desiredSalary = desiredSalary; }
    public String getAvailabilityNotice() { return availabilityNotice; }
    public void setAvailabilityNotice(String availabilityNotice) { this.availabilityNotice = availabilityNotice; }
    public String getWorkEnvironmentPreference() { return workEnvironmentPreference; }
    public void setWorkEnvironmentPreference(String workEnvironmentPreference) { this.workEnvironmentPreference = workEnvironmentPreference; }
    public String getRelocationPreference() { return relocationPreference; }
    public void setRelocationPreference(String relocationPreference) { this.relocationPreference = relocationPreference; }
    public String getTravelAvailability() { return travelAvailability; }
    public void setTravelAvailability(String travelAvailability) { this.travelAvailability = travelAvailability; }
    public String getLinkedin() { return linkedin; }
    public void setLinkedin(String linkedin) { this.linkedin = linkedin; }
    public String getGithub() { return github; }
    public void setGithub(String github) { this.github = github; }
    public String getPortfolio() { return portfolio; }
    public void setPortfolio(String portfolio) { this.portfolio = portfolio; }
    public List<Object> getTags() { return tags; }
    public void setTags(List<Object> tags) { this.tags = tags; }
    public String getTimeZone() { return timeZone; }
    public void setTimeZone(String timeZone) { this.timeZone = timeZone; }
    public ZonedDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; }
}
