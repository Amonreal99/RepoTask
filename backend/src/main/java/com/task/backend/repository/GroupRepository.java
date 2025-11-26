package com.task.backend.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.backend.entity.GroupEntity;

public interface GroupRepository extends JpaRepository<GroupEntity, UUID> {

    List<GroupEntity> findAllByGroup(UUID groupId);

    List<GroupEntity> findAllByProject_ProjectId(UUID projectId);

    Optional<GroupEntity> findAllByProject_ProjectIdAndGroup(UUID projectId, UUID groupId);

    boolean existsByGroupAndProject_ProjectId(UUID groupId, UUID projectId);

}
