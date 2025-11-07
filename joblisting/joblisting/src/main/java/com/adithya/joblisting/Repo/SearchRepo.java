package com.adithya.joblisting.Repo;

import model.Post;

import java.util.List;

public interface SearchRepo {
    List<Post> findByText(String text);
}
