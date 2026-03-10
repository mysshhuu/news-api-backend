package com.mysha.newsapp.dto;

public class ArticleResponse {

    private String author;
    private String title;
    private String description;
    private String url;
    private String publishedAt;

    public ArticleResponse() {}

    public String getAuthor() {
        return author;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getUrl() {
        return url;
    }

    public String getPublishedAt() {
        return publishedAt;
    }
}