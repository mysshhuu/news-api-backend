package com.mysha.newsapp.dto;

public class ArticleDTO {

    private String title;
    private String author;
    private String url;
    private String publishedAt;
    private String description;

    public ArticleDTO(String title, String author, String url, String publishedAt, String description) {
        this.title = title;
        this.author = author;
        this.url = url;
        this.publishedAt = publishedAt;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getUrl() {
        return url;
    }

    public String getPublishedAt() {
        return publishedAt;
    }

    public String getDescription() {
        return description;
    }
}