package com.blog.app.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.blog.app.entity.Post;
import com.blog.app.repository.PostRepository;
import com.blog.app.service.PostService;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository repo;

    @Override
    public Page<Post> getAll(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }

    @Override
    public Post save(Post post) {
        return repo.save(post);
    }

    @Override
    public Post getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public Page<Post> search(String keyword, int page, int size) {
        return repo.findByTitleContaining(
                keyword,
                PageRequest.of(page, size));
    }
    
    @Override
    public long getTotalPosts() {
        return repo.count();
    }

    @Override
    public List<Post> getLatestPosts() {
        return repo.findTop5ByOrderByCreatedAtDesc();
    }

}
