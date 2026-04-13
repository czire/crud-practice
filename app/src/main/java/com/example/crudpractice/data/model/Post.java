package com.example.crudpractice.data.model;

public class Post extends BaseModel {
    private int authorId;
    private String title, description, category;

    public Post(int authorId, String title, String description, String category) {
        this.authorId = authorId;
        this.title = title;
        this.description = description;
        this.category = category;
    }

    public int getAuthorId() {
        return authorId;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
