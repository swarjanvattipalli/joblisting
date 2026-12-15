package com.swarjan.joblisting.controller;

import com.swarjan.joblisting.model.Post;
import com.swarjan.joblisting.repo.PostRepository;
import com.swarjan.joblisting.repo.SearchRepository;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.List;

@RestController
public class TestingController {

    @Autowired
    private SearchRepository searchRepo;

    @Autowired
    private PostRepository repo;

    @Hidden
    @RequestMapping("/")
    public void display(HttpServletResponse response) throws IOException {
        response.sendRedirect("swagger-ui/index.html");
    }

    @GetMapping("/posts")
    public ResponseEntity<List<Post>> getAllPosts(){
        return new ResponseEntity<>(repo.findAll(), HttpStatus.OK);
    }

    @PostMapping("/post")
    public Post postJob(@RequestBody Post post){
        return repo.save(post);
    }

    @GetMapping("/posts/{text}")
    public List<Post> getByText(@PathVariable String text){
        return searchRepo.searchByText(text);
    }
}
