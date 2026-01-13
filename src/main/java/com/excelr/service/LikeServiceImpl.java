package com.excelr.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.excelr.entity.Post;
import com.excelr.entity.PostLike;
import com.excelr.entity.User;
import com.excelr.repository.PostLikeRepository;
import com.excelr.repository.PostRepository;
import com.excelr.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class LikeServiceImpl implements LikeService {

    @Autowired
    private PostLikeRepository likeRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PostRepository postRepo;

    @Override
    public void likePost(Integer userId, Integer postId) {

        if (!likeRepo.existsByUserIdAndPostId(userId, postId)) {

            User user = userRepo.findById(userId).orElseThrow();
            Post post = postRepo.findById(postId).orElseThrow();

            PostLike like = new PostLike();
            like.setUser(user);
            like.setPost(post);

            likeRepo.save(like);
        }
    }

    @Override
    @Transactional  
    public void unlikePost(Integer userId, Integer postId) {

        likeRepo.deleteByUserIdAndPostId(userId, postId);
    }

    @Override
    public long getLikeCount(Integer postId) {

        return likeRepo.countByPostId(postId);
    }

    @Override
    public boolean isPostLikedByUser(Integer userId, Integer postId) {

        return likeRepo.existsByUserIdAndPostId(userId, postId);
    }
}
