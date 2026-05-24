package com.pumpstation.controller;

import com.pumpstation.entity.Article;
import com.pumpstation.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/articles")
public class ArticleController {
    @Autowired
    private ArticleService articleService;

    @GetMapping
    public List<Article> getAllArticles(){
        return articleService.getAllArticles();
    }
    @GetMapping("/{id}")
    public Article getArticlesById(@PathVariable Long id){
        return articleService.getArticleById(id);
    }
}
