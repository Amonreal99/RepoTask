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
import jakarta.persistence.Table;

@Entity
@Table(name = "groups")
public class GroupEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "group_id")
    private UUID group;

    @Column(name = "group_name", nullable = false)
    private String groupName;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id", nullable = false)
    private ProjectEntity project;

    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PostEntity> posts = new ArrayList<>();

    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GroupMembersEntity> members = new ArrayList<>();

    public GroupEntity() {
    }

    public GroupEntity(String groupName, ProjectEntity project) {
        this.groupName = groupName;
        this.project = project;
    }

//Getters 
    public UUID getGroup() {
        return group;
    }

    public String getGroupName() {
        return groupName;
    }

    public ProjectEntity getProject() {
        return project;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<PostEntity> getPosts() {
        return posts;
    }

    public List<GroupMembersEntity> getMembers() {
        return members;
    }
//Settere

    public void setGroup(UUID group) {
        this.group = group;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public void setProject(ProjectEntity project) {
        this.project = project;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setPosts(List<PostEntity> posts) {
        this.posts = posts;
    }

    public void setMembers(List<GroupMembersEntity> members) {
        this.members = members;
    }

    public void addPost(PostEntity post) {
        posts.add(post);
        post.setGroup(this);
    }

    public void removePost(PostEntity post) {
        posts.remove(post);
        post.setGroup(null);
    }

    public void addMember(GroupMembersEntity member) {
        members.add(member);
        member.setGroup(this);
    }

    public void removeMember(GroupMembersEntity member) {
        members.remove(member);
        member.setGroup(null);
    }

}
