package com.task.backend.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.backend.entity.ProjectMembersEntity;
import com.task.backend.entity.ProjectRole;

public interface ProjectMembersRepository extends JpaRepository<ProjectMembersEntity, UUID> {

    List<ProjectMembersEntity> findAllByUser_Username(String username);

    List<ProjectMembersEntity> findAllByUser_User(UUID user);

    List<ProjectMembersEntity> findAllByProject_ProjectId(UUID projectId);

    Optional<ProjectMembersEntity> findByProject_ProjectIdAndUser_User(UUID projectId, UUID user);

    boolean existsByProject_ProjectIdAndUser_User(UUID projectId, UUID user);

    boolean existsByProject_ProjectIdAndUser_Username(UUID projectId, UUID username);

    List<ProjectMembersEntity> findAllByProject_ProjectIdAndRole(UUID projectId, ProjectRole role);

    void deleteByProject_ProjectIdAndUser_User(UUID projectId, UUID user);

    long countByProject_ProjectId(UUID projectId);
}
