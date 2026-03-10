package com.mysha.newsapp.dto;

import java.util.List;

public class NewsApiResponse {

    private String status;
    private int totalResults;
    private List<ArticleResponse> articles;

    public NewsApiResponse() {}

    public String getStatus() {
        return status;
    }

    public int getTotalResults() {
        return totalResults;
    }

    public List<ArticleResponse> getArticles() {
        return articles;
    }
}