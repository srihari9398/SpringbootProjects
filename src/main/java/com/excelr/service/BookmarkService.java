package com.excelr.service;

import java.util.List;
import com.excelr.entity.Bookmark;

public interface BookmarkService {

    void savePost(Integer userId, Integer postId);

    void removePost(Integer userId, Integer postId);

    boolean isPostSaved(Integer userId, Integer postId);

    List<Bookmark> getSavedPosts(Integer userId);
}