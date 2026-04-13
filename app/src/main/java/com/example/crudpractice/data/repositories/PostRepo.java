package com.example.crudpractice.data.repositories;

import com.example.crudpractice.data.AppDatabase;
import com.example.crudpractice.data.model.Post;

import java.util.List;

public class PostRepo {
    public static List<Post> getAllPost() {
        return AppDatabase.getPostRepo().getAll();
    }

    public static void addPost(Post post) {
        AppDatabase.getPostRepo().add(post);
    }

    public static void deletePost(int id) {
        AppDatabase.getPostRepo().delete(id);
    }

    public static void updatePost(Post post) {
        AppDatabase.getPostRepo().update(post);
    }

    public static List<Post> getAllUserPost(int userId) {
        return AppDatabase.getPostRepo().getAllWhere(t -> t.getAuthorId() == userId);
    }
}
