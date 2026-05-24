package com.pumpstation.service;

import com.pumpstation.entity.Article;

import com.pumpstation.mapper.ArticleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ArticleService {

   // @Autowired
   // private ArticleMapper articleMapper;
private List<Article> articles=new ArrayList<>();
    public List<Article> getAllArticles(){
        List<Article> list = new ArrayList<>();

        Article a1 = new Article();
        a1.setId(1L);
        a1.setTitle("第一篇文章");
        a1.setContent("111");
        a1.setCreateTime("2026-05-23");
        list.add(a1);

        Article a2 = new Article();
        a2.setId(2L);
        a2.setTitle("第二篇文章");
        a2.setContent("222");
        a2.setCreateTime("2026-05-23");
        list.add(a2);

        return list;
    }
    public Article getArticleById(Long id) {
        for (Article a : articles) {
            if (a.getId().equals(id)) {
                return a;
            }
        }
        return null;
    }
    public Article createArticle(Article article){
        long newId=articles.stream().mapToLong(Article::getId).max().orElse(0L)+1;
        article.setId(newId);
        if(article.getCreateTime()==null){
            article.setCreateTime("2026-05-23");
        }
        articles.add(article);
        return article;
    }
}
