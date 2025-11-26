package com.task.backend.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.backend.entity.PostEntity;

public interface PostRepository extends JpaRepository<PostEntity, UUID> {

}
