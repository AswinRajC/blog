package com.blog.app.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import com.blog.app.entity.Comment;
import com.blog.app.service.CommentService;

@Controller
public class CommentController {

    @Autowired
    private CommentService service;

    @PostMapping("/comment/save")
    public String save(
            Long postId,
            String message) {

        Comment c = new Comment();
        c.setPostId(postId);
        c.setMessage(message);
        c.setCreatedAt(LocalDateTime.now());

        service.save(c);

        return "redirect:/post/" + postId;
    }
}
