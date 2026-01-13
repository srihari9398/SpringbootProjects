package com.excelr.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.excelr.entity.Bookmark;
import com.excelr.entity.User;
import com.excelr.service.BookmarkService;

import jakarta.servlet.http.HttpSession;

@Controller
public class BookmarkController {

    @Autowired
    private BookmarkService bookmarkService;

    @PostMapping("/bookmarks/toggle/{postId}")
    @ResponseBody
    public String toggleBookmark(
            @PathVariable Integer postId,
            HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "LOGIN_REQUIRED";
        }

        Integer userId = user.getId();

        if (bookmarkService.isPostSaved(userId, postId)) {
            bookmarkService.removePost(userId, postId);
            return "REMOVED";
        } else {
            bookmarkService.savePost(userId, postId);
            return "SAVED";
        }
    }

    @GetMapping("/bookmarks")
    public String savedPosts(HttpSession session,
                             org.springframework.ui.Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        List<Bookmark> bookmarks =
                bookmarkService.getSavedPosts(user.getId());

        model.addAttribute("bookmarks", bookmarks);

        return "saved_posts";
    }
}
