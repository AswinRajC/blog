package com.blog.app.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.blog.app.entity.Post;

public interface PostService {

    Page<Post> getAll(int page, int size);

    Post save(Post post);

    Post getById(Long id);

    void delete(Long id);

    Page<Post> search(String keyword, int page, int size);
    
    long getTotalPosts();

    List<Post> getLatestPosts();

}
