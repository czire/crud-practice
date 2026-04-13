package com.example.crudpractice.data;

import com.example.crudpractice.data.model.Post;

import java.util.ArrayList;
import java.util.List;

public class MockRepo {
    private static final List<Post> posts = new ArrayList<>();

    public static void addPost(Post post) {
        populateMockData();
        posts.add(post);
    }

    public static List<Post> getAllPost() {
        populateMockData();
        return new ArrayList<>(posts);
    }

    public static void updatePost(Post newPost) {
        populateMockData();
        for (int i = 0; i < posts.size(); i++) {
            Post post = posts.get(i);
            if (post.getId() == newPost.getId()) {
                posts.set(i, newPost);
                return;
            }
        }
    }

    public static void deletePost(int id) {
        posts.removeIf(p -> p.getId() == id);
    }

    public static void populateMockData() {
        if (posts.isEmpty()) {
            posts.add(new Post(1, "Title 1", "Description 1", "Book"));
            posts.add(new Post(1, "Title 2", "Description 2", "Electronics"));
            posts.add(new Post(1, "Title 3", "Description 3", "School Supplies"));
            posts.add(new Post(1, "Title 4", "Description 4", "Clothing"));
            posts.add(new Post(1, "Title 5", "Description 5", "Others"));
        }
    }
}
