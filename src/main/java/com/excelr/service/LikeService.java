package com.excelr.service;

public interface LikeService {

    void likePost(Integer userId, Integer postId);

    void unlikePost(Integer userId, Integer postId);

    long getLikeCount(Integer postId);

    boolean isPostLikedByUser(Integer userId, Integer postId);
}
