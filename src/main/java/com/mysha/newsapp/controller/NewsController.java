package com.mysha.newsapp.controller;

import com.mysha.newsapp.dto.ArticleDTO;
import com.mysha.newsapp.response.ApiResponse;
import com.mysha.newsapp.service.NewsService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/news")
public class NewsController {

    private final NewsService newsService;

    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }

    @GetMapping("/search")
    public ApiResponse<List<ArticleDTO>> searchNews(
            @RequestParam String query,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {

        List<ArticleDTO> articles = newsService.searchNews(query, page, size);

        return new ApiResponse<>("success", articles);
    }
}