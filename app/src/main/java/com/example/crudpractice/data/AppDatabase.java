package com.example.crudpractice.data;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.crudpractice.data.model.Post;
import com.example.crudpractice.data.model.User;
import com.example.crudpractice.data.repositories.BaseRepo;

public class AppDatabase {
    private static BaseRepo<User> userRepo;
    private static BaseRepo<Post> postRepo;

    public static void init(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("db", MODE_PRIVATE);
        userRepo = new BaseRepo<>(prefs, User.class);
        postRepo = new BaseRepo<>(prefs, Post.class);

        populateMockData();
    }

    private static void populateMockData() {
        if (userRepo.getAll().isEmpty()) {
            // TODO: Populate users
            userRepo.add(new User("admin", "admin", "admin"));
        }

        if (postRepo.getAll().isEmpty()) {
            // TODO: Populate post
            postRepo.add(new Post(1, "Title 1", "Description 1", "Book"));
            postRepo.add(new Post(1, "Title 2", "Description 2", "Electronics"));
            postRepo.add(new Post(1, "Title 3", "Description 3", "School Supplies"));
            postRepo.add(new Post(1, "Title 4", "Description 4", "Clothing"));
            postRepo.add(new Post(1, "Title 5", "Description 5", "Others"));
        }
    }

    public static BaseRepo<User> getUserRepo() {
        return userRepo;
    }

    public static BaseRepo<Post> getPostRepo() {
        return postRepo;
    }


}
