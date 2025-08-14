package org.example.feignclient.service;

import org.example.feignclient.config.PostConfiguration;
import org.example.feignclient.model.Post;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "post-service", url = "${spring.cloud.openfeign.post.service.url}",
configuration = PostConfiguration.class)
public interface PostService {

    @GetMapping("/posts")
    List<Post> getAllPosts();

    @GetMapping("/posts/{id}")
    Post getPost(@PathVariable("id") int id);
}
