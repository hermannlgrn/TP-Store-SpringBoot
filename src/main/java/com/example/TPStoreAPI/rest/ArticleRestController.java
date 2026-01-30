package com.example.TPStoreAPI.rest;

import com.example.TPStoreAPI.bo.ArticleService;
import com.example.TPStoreAPI.bo.Article;
import com.example.TPStoreAPI.bo.ResponseCode;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ArticleRestController {
    private final ArticleService serviceArticle;

    public ArticleRestController(ArticleService serviceArticle) {
        this.serviceArticle = serviceArticle;
    }

    @GetMapping("/article")
    public ResponseCode<List<Article>> getAll(){
        return serviceArticle.getAll();
    }

    @GetMapping("/article/{id}")
    public ResponseCode<Article> getArticle(@PathVariable("id") Long id) {
        return serviceArticle.getArticle(id);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseCode<Boolean> deleteArticle(@PathVariable("id") Long id){
        return serviceArticle.deleteArticle(id);
    }

    @PostMapping("/save")
    public ResponseCode<Article> saveArticle(@RequestBody Article articleAEnregistrer){
        return serviceArticle.saveArticle(articleAEnregistrer);
    }
}
