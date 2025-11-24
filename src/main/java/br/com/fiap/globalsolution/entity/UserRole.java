package br.com.fiap.globalsolution.entity;

public enum UserRole
{
    HR("Human Resources"),
    USER("USER");

    private String description;

    UserRole(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
