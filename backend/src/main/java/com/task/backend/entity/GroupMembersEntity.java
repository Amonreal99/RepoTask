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

@Entity
@Table(name = "group_members")
public class GroupMembersEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "gmember_id")
    private UUID groupMemberId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "group_id", nullable = false)
    private GroupEntity group;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GroupRole role = GroupRole.VIEWER;

    public GroupMembersEntity() {
    }

    public GroupMembersEntity(GroupEntity group, UserEntity user, GroupRole role) {
        this.group = group;
        this.user = user;
        this.role = role;
    }

    //Getter
    public UUID getGroupMemberId() {
        return groupMemberId;
    }

    public GroupEntity getGroup() {
        return group;
    }

    public UserEntity getUser() {
        return user;
    }

    public GroupRole getRole() {
        return role;
    }

    //Setters
    public void setGroupMemberId(UUID groupMemberId) {
        this.groupMemberId = groupMemberId;
    }

    public void setGroup(GroupEntity group) {
        this.group = group;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public void setRole(GroupRole role) {
        this.role = role;
    }
}
