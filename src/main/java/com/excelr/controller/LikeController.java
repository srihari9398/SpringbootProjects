package com.excelr.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.excelr.entity.User;
import com.excelr.service.LikeService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/likes")
public class LikeController {

    @Autowired
    private LikeService likeService;

    @PostMapping("/toggle/{postId}")
    public long toggleLike(
            @PathVariable Integer postId,
            HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return -1;   // not logged in
        }

        Integer userId = user.getId();

        if (likeService.isPostLikedByUser(userId, postId)) {
            likeService.unlikePost(userId, postId);
        } else {
            likeService.likePost(userId, postId);
        }

        return likeService.getLikeCount(postId);
    }
}
