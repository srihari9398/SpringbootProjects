package com.excelr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import com.excelr.entity.PostLike;

import jakarta.transaction.Transactional;

public interface PostLikeRepository extends JpaRepository<PostLike, Integer> {

    boolean existsByUserIdAndPostId(Integer userId, Integer postId);

    long countByPostId(Integer postId);

    @Modifying
    @Transactional
    void deleteByUserIdAndPostId(Integer userId, Integer postId);
}