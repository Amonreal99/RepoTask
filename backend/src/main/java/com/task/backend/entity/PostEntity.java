package com.task.backend.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "posts")
public class PostEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "post_id")
    private UUID post;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id", nullable = false)
    private ProjectEntity project;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "group_id", nullable = false)
    private GroupEntity group;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private UserEntity user;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "subject", nullable = false, length = 200)
    private String subject;

    @Column(name = "text_body", nullable = false, length = 5000)
    private String textBody;

    @Column(name = "upload_url", nullable = true)
    private String uploadURL;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "due_date", nullable = false)
    private LocalDateTime dueDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PostStatus status = PostStatus.LOW;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CommentsEntity> comments = new ArrayList<>();

    public PostEntity() {
    }

    public PostEntity(ProjectEntity project, GroupEntity group, UserEntity user, String title, String subject,
            String textBody, String uploadURL, LocalDateTime createdAt, LocalDateTime dueDate, PostStatus status) {
        this.project = project;
        this.group = group;
        this.user = user;
        this.title = title;
        this.subject = subject;
        this.textBody = textBody;
        this.uploadURL = uploadURL;
        this.createdAt = createdAt;
        this.dueDate = dueDate;
        this.status = status;
    }

    //Getter
    public UUID getPost() {
        return post;
    }

    public ProjectEntity getProject() {
        return project;
    }

    public GroupEntity getGroup() {
        return group;
    }

    public UserEntity getUser() {
        return user;
    }

    public String getTitle() {
        return title;
    }

    public String getSubject() {
        return subject;
    }

    public String getTextBody() {
        return textBody;
    }

    public String getUploadURL() {
        return uploadURL;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public PostStatus getStatus() {
        return status;
    }

    public List<CommentsEntity> getComments() {
        return comments;
    }

    //Setter
    public void setProject(ProjectEntity project) {
        this.project = project;
    }

    public void setGroup(GroupEntity group) {
        this.group = group;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setTextBody(String textBody) {
        this.textBody = textBody;
    }

    public void setUploadURL(String uploadURL) {
        this.uploadURL = uploadURL;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    public void setStatus(PostStatus status) {
        this.status = status;
    }

    public void setComments(List<CommentsEntity> comments) {
        this.comments = comments;
    }

}
