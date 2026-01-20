package com.blog.app.service;

import java.util.List;

import com.blog.app.entity.Comment;

public interface CommentService {

    Comment save(Comment comment);

    List<Comment> getByPostId(Long postId);
    
    long getTotalComments();

}
