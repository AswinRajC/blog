package com.blog.app.controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.blog.app.entity.Post;
import com.blog.app.service.CommentService;
import com.blog.app.service.PostService;

@Controller
public class PostController {

    @Autowired
    private PostService postService;

    @Autowired
    private CommentService commentService;

    // ======================
    // HOME + PAGINATION
    // ======================
    @GetMapping("/posts")
    public String home(
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        Page<Post> posts =
                postService.getAll(page, 5);

        model.addAttribute("posts", posts);
        model.addAttribute("currentPage", page);

        return "index";
    }

    // ======================
    // CREATE PAGE
    // ======================
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("post", new Post());
        return "create-post";
    }

    // ======================
    // EDIT PAGE
    // ======================
    @GetMapping("/edit/{id}")
    public String editPost(
            @PathVariable Long id,
            Model model) {

        Post post = postService.getById(id);

        model.addAttribute("post", post);

        return "create-post";
    }

    // ======================
    // SAVE (CREATE + UPDATE)
    // ======================
    @PostMapping("/save")
    public String save(
            @RequestParam("file") MultipartFile file,
            Post post) throws Exception {

        // upload new image only if selected
        if (!file.isEmpty()) {

            String name =
                    System.currentTimeMillis()
                    + "_" + file.getOriginalFilename();

            Path path = Paths.get(
                "C:/Users/user/Desktop/blog-uploads/" + name
            );

            Files.write(path, file.getBytes());
            post.setImagePath(name);
        }

        // set created date only for new post
        if (post.getId() == null) {
            post.setCreatedAt(LocalDateTime.now());
        }

        postService.save(post);

        return "redirect:/";
    }

    // ======================
    // VIEW POST DETAILS
    // ======================
    @GetMapping("/post/{id}")
    public String viewPost(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "post",
                postService.getById(id));

        model.addAttribute(
                "comments",
                commentService.getByPostId(id));

        return "post-details";
    }

    // ======================
    // SEARCH POSTS
    // ======================
    @GetMapping("/search")
    public String search(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        Page<Post> posts =
                postService.search(keyword, page, 5);

        model.addAttribute("posts", posts);
        model.addAttribute("currentPage", page);
        model.addAttribute("keyword", keyword);

        return "index";
    }
}
