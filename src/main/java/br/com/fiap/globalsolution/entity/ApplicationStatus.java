package br.com.fiap.globalsolution.entity;

public enum ApplicationStatus
{
    PENDING("Pending"),
    REVIEWING("REVIEWING"),
    INTERVIEW_SCHEDULED("INTERVIEW_SCH"),
    INTERVIEW_COMPLETED("INTERVIEW_COMPLETED"),
    APPROVED("APPROVED"),
    REJECTED("REJECTED");

    private String description;

    ApplicationStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
