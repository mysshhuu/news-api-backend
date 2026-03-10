package com.mysha.newsapp.service;

import com.mysha.newsapp.dto.ArticleDTO;
import com.mysha.newsapp.dto.ArticleResponse;
import com.mysha.newsapp.dto.NewsApiResponse;
import com.mysha.newsapp.model.Article;
import com.mysha.newsapp.repository.ArticleRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NewsService {

    private static final Logger logger = LoggerFactory.getLogger(NewsService.class);

    @Value("${news.api.key}")
    private String apiKey;

    private final ArticleRepository articleRepository;

    public NewsService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public List<ArticleDTO> searchNews(String query, int page, int size) {

        logger.info("Search request received for query: {}", query);

        String url = "https://newsapi.org/v2/everything?q="
                + query
                + "&sortBy=publishedAt"
                + "&page=" + page
                + "&pageSize=" + size
                + "&apiKey=" + apiKey;

        logger.info("Calling NewsAPI");

        RestTemplate restTemplate = new RestTemplate();

        NewsApiResponse response =
                restTemplate.getForObject(url, NewsApiResponse.class);

        if (response == null || response.getArticles() == null) {
            logger.error("NewsAPI returned empty response");
            return new ArrayList<>();
        }

        logger.info("Received {} articles from NewsAPI", response.getArticles().size());

        return response.getArticles().stream()
                .map(article -> {

                    Article entity = new Article();
                    entity.setTitle(article.getTitle());
                    entity.setAuthor(article.getAuthor());
                    entity.setUrl(article.getUrl());
                    entity.setDescription(article.getDescription());

                    articleRepository.save(entity);

                    return new ArticleDTO(
                            article.getTitle(),
                            article.getAuthor(),
                            article.getUrl(),
                            article.getPublishedAt(),
                            article.getDescription()
                    );
                })
                .collect(Collectors.toList());
    }
}