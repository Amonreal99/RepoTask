package com.task.backend.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.backend.entity.CommentsEntity;

public interface CommentsRepository extends JpaRepository<CommentsEntity, UUID> {
}
