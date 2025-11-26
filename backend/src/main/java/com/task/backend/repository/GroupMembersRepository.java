package com.task.backend.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.backend.entity.GroupMembersEntity;
import com.task.backend.entity.GroupRole;

public interface GroupMembersRepository extends JpaRepository<GroupMembersEntity, UUID> {

    List<GroupMembersEntity> findAllByGroup_Group(UUID group);

    List<GroupMembersEntity> findAllByUser_User(UUID user);

    Optional<GroupMembersEntity> findByGroup_GroupAndUser_User(UUID groupMemberId, UUID user);

    List<GroupMembersEntity> findAllByUser_Username(String username);

    Optional<GroupMembersEntity> findByGroup_GroupAndUser_Username(UUID groupMemberId, String username);

    List<GroupMembersEntity> findAllByGroup_GroupAndRole(UUID groupMemberId, GroupRole role);

    boolean existsByGroup_GroupAndUser_User(UUID groupMemberId, String user);

    void deleteByGroup_GroupAndUser_User(UUID group, UUID user);

    long countByGroup_Group(UUID group);
}
