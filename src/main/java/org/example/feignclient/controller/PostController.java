package org.example.feignclient.controller;

import org.example.feignclient.model.Post;
import org.example.feignclient.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController(value = "/posts")
public class PostController {

    @Autowired
    private PostService postService;

    // Define endpoints here, e.g., for creating, retrieving, updating, and deleting posts
    @GetMapping("/posts")
    public  List<Post> getAllPosts() {
        return postService.getAllPosts();
    }
    @GetMapping("/posts/{id}")
    public Post getPostById(@PathVariable("id") int id) {
        return postService.getPost(id);
    }
}
