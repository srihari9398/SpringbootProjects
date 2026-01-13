package com.excelr.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.excelr.entity.Bookmark;

public interface BookmarkRepository extends JpaRepository<Bookmark, Integer> {

    boolean existsByUserIdAndPostId(Integer userId, Integer postId);

    void deleteByUserIdAndPostId(Integer userId, Integer postId);

    List<Bookmark> findByUserId(Integer userId);
}
