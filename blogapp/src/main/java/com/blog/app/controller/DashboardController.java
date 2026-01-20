package com.blog.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.blog.app.service.CommentService;
import com.blog.app.service.PostService;

@Controller
public class DashboardController {

    @Autowired
    private PostService postService;

    @Autowired
    private CommentService commentService;

    @GetMapping("/")
    public String dashboard(Model model) {

        model.addAttribute("postCount",
                postService.getTotalPosts());

        model.addAttribute("commentCount",
                commentService.getTotalComments());

        model.addAttribute("latestPosts",
                postService.getLatestPosts());

        return "dashboard";
    }
}
