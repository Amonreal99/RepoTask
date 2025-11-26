package com.task.backend.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.backend.entity.ProjectEntity;

public interface ProjectRepository extends JpaRepository<ProjectEntity, UUID> {

    List<ProjectEntity> findAllByOwnerId_User(UUID user);

    Optional<ProjectEntity> findByProjectIdAndOwnerId_User(UUID projectId, UUID user);

    Optional<ProjectEntity> findByProjectId(UUID projectId);

    List<ProjectEntity> findAllByOwnerId_Username(UUID username);

    boolean existsByProjectIdAndOwnerId_User(UUID projectId, UUID user);

    void deleteByProjectIdAndOwnerId_User(UUID projectId, UUID user);
}
