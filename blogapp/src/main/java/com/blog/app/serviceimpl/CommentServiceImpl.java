package com.blog.app.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blog.app.entity.Comment;
import com.blog.app.repository.CommentRepository;
import com.blog.app.service.CommentService;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository repo;

    @Override
    public Comment save(Comment comment) {
        return repo.save(comment);
    }

    @Override
    public List<Comment> getByPostId(Long postId) {
        return repo.findByPostId(postId);
    }
    
    @Override
    public long getTotalComments() {
        return repo.count();
    }

}
