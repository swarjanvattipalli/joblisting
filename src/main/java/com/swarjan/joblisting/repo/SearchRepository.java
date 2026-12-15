package com.swarjan.joblisting.repo;

import com.swarjan.joblisting.model.Post;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface SearchRepository {
    public List<Post> searchByText(String text);

}
