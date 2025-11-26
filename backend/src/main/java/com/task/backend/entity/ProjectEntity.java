package com.task.backend.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "projects")
public class ProjectEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "project_id")
    private UUID projectId;

    @Column(name = "project_name", nullable = false)
    private String projectName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private UserEntity ownerId;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GroupEntity> groups = new ArrayList<>();

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectMembersEntity> members = new ArrayList<>();

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PostEntity> posts = new ArrayList<>();

    public ProjectEntity() {
    }

    public ProjectEntity(String projectName, UserEntity ownerId) {
        this.projectName = projectName;
        this.ownerId = ownerId;
    }

    @PrePersist
    public void onPrePersist() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onPreUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    //Getters
    public UUID getProjectId() {
        return projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public UserEntity getOwnerId() {
        return ownerId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public List<GroupEntity> getGroups() {
        return groups;
    }

    public List<ProjectMembersEntity> getMembers() {
        return members;
    }

    public List<PostEntity> getPosts() {
        return posts;
    }

    //Setters
    public void setProjectId(UUID projectId) {
        this.projectId = projectId;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public void setOwnerId(UserEntity ownerId) {
        this.ownerId = ownerId;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setGroups(List<GroupEntity> groups) {
        this.groups = groups;
    }

    public void setMembers(List<ProjectMembersEntity> members) {
        this.members = members;
    }

    public void setPosts(List<PostEntity> posts) {
        this.posts = posts;
    }

    public void addGroup(GroupEntity group) {
        groups.add(group);
        group.setProject(this);
    }

    public void removeGroup(GroupEntity group) {
        groups.remove(group);
        group.setProject(null);
    }

    public void addMember(ProjectMembersEntity member) {
        members.add(member);
        member.setProject(this);

    }

    public void removeMember(ProjectMembersEntity member) {
        members.add(member);
        member.setProject(null);
    }

    public void addPost(PostEntity post) {
        posts.add(post);
        post.setProject(this);
    }

    public void removePost(PostEntity post) {
        posts.remove(post);
        post.setProject(null);
    }

}
