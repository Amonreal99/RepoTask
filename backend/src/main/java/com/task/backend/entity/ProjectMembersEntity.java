package com.task.backend.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "project_members",
        uniqueConstraints = @UniqueConstraint(columnNames = {"project_id", "user_id"}))
public class ProjectMembersEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "member_id")
    private UUID projectMemberId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_name", nullable = false)
    private ProjectEntity project;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectRole role = ProjectRole.VIEWER;

    public ProjectMembersEntity() {
    }

    public ProjectMembersEntity(ProjectEntity project, UserEntity user, ProjectRole role) {
        this.project = project;
        this.user = user;
        this.role = role;
    }

    //Getters
    public UUID getProjectMemeberId() {
        return projectMemberId;
    }

    public ProjectEntity getProject() {
        return project;
    }

    public UserEntity getUser() {
        return user;
    }

    public ProjectRole getRole() {
        return role;
    }

    //Setters
    public void setProjectMemberId(UUID projectMemberId) {
        this.projectMemberId = projectMemberId;
    }

    public void setProject(ProjectEntity project) {
        this.project = project;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public void setRole(ProjectRole role) {
        this.role = role;
    }

}
