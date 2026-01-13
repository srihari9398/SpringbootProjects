package com.excelr.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.excelr.entity.Bookmark;
import com.excelr.entity.Post;
import com.excelr.entity.User;
import com.excelr.repository.BookmarkRepository;
import com.excelr.repository.PostRepository;
import com.excelr.repository.UserRepository;

@Service
public class BookmarkServiceImpl implements BookmarkService {

    @Autowired
    private BookmarkRepository bookmarkRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PostRepository postRepo;

    @Override
    public void savePost(Integer userId, Integer postId) {
        if (!bookmarkRepo.existsByUserIdAndPostId(userId, postId)) {
            User user = userRepo.findById(userId).orElseThrow();
            Post post = postRepo.findById(postId).orElseThrow();

            Bookmark bookmark = new Bookmark();
            bookmark.setUser(user);
            bookmark.setPost(post);

            bookmarkRepo.save(bookmark);
        }
    }

    @Override
    public void removePost(Integer userId, Integer postId) {
        bookmarkRepo.deleteByUserIdAndPostId(userId, postId);
    }

    @Override
    public boolean isPostSaved(Integer userId, Integer postId) {
        return bookmarkRepo.existsByUserIdAndPostId(userId, postId);
    }

    @Override
    public List<Bookmark> getSavedPosts(Integer userId) {
        return bookmarkRepo.findByUserId(userId);
    }
}
