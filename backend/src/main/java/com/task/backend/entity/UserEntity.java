package com.task.backend.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @Column(name = "user_id")
    private UUID user = UUID.randomUUID();

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "hashed_password", nullable = false)
    private String hashedPassword;

    @OneToMany(mappedBy = "ownerId", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectEntity> projects = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectMembersEntity> projectMembers = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GroupMembersEntity> groupMembers = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PostEntity> posts = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CommentsEntity> comments = new ArrayList<>();

    public UserEntity() {
    }

    public UserEntity(String username, String email, String hashedPassword) {
        this.username = username;
        this.email = email;
        this.hashedPassword = hashedPassword;
    }
//Getters

    public UUID getUser() {
        return user;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getHashedPassword() {
        return hashedPassword;
    }

    public List<ProjectEntity> getProjects() {
        return projects;
    }

    public List<ProjectMembersEntity> getProjectMembers() {
        return projectMembers;
    }

    public List<GroupMembersEntity> getGroupMembers() {
        return groupMembers;
    }

    public List<PostEntity> getPosts() {
        return posts;
    }

    public List<CommentsEntity> getComments() {
        return comments;
    }

//Setters
    public void setUser(UUID user) {
        this.user = user;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setHashedPassword(String hashedPassword) {
        this.hashedPassword = hashedPassword;
    }

    public void setProjects(List<ProjectEntity> projects) {
        this.projects = projects;
    }

    public void setProjectMembers(List<ProjectMembersEntity> projectMembers) {
        this.projectMembers = projectMembers;
    }

    public void setGroupMembers(List<GroupMembersEntity> groupMembers) {
        this.groupMembers = groupMembers;
    }

    public void setPosts(List<PostEntity> posts) {
        this.posts = posts;
    }

    public void setComments(List<CommentsEntity> comments) {
        this.comments = comments;
    }

    public void addProject(ProjectEntity proj) {
        projects.add(proj);
        proj.setOwnerId(this);
    }

    public void removeProject(ProjectEntity proj) {
        projects.remove(proj);
        proj.setOwnerId(null);
    }

    public void addProjectMember(ProjectMembersEntity projectMember) {
        projectMembers.add(projectMember);
        projectMember.setUser(this);
    }

    public void removeProjectMember(ProjectMembersEntity projectMember) {
        projectMembers.remove(projectMember);
        projectMember.setUser(null);
    }

    public void addGroupMember(GroupMembersEntity groupMember) {
        groupMembers.add(groupMember);
        groupMember.setUser(this);
    }

    public void removeGroupMember(GroupMembersEntity groupMember) {
        groupMembers.remove(groupMember);
        groupMember.setUser(null);
    }

    public void addPost(PostEntity post) {
        posts.add(post);
        post.setUser(this);
    }

    public void removePost(PostEntity post) {
        posts.remove(post);
        post.setUser(null);
    }

    public void addComment(CommentsEntity comment) {
        comments.add(comment);
        comment.setUser(this);
    }

    public void removeComment(CommentsEntity comment) {
        comments.remove(comment);
        comment.setUser(null);
    }

}
