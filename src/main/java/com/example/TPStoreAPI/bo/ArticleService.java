package com.example.TPStoreAPI.bo;

import com.example.TPStoreAPI.dao.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleService {
    private final ArticleRepository depotArticles;

    public ArticleService(ArticleRepository depotArticles) {
        this.depotArticles = depotArticles;
    }

    public ResponseCode<List<Article>> getAll(){
        List<Article> listeArticles = depotArticles.findAll();
        return new ResponseCode<List<Article>>("202", "Msg getAll success", listeArticles);
    }

    public ResponseCode<Article> getArticle(Long id) {
        Article articleTrouve = depotArticles.findById(id).orElseGet(null);
        if (articleTrouve == null){
            return new ResponseCode<Article>("703", "Msg getArticle not found", null);
        }

        return new ResponseCode<Article>("202", "Msg getArticle success", articleTrouve);
    }

    public ResponseCode<Boolean> deleteArticle(Long id){
        boolean existeDeja = depotArticles.existsById(id);
        if (existeDeja) {
            depotArticles.deleteById(id);
            return new ResponseCode<Boolean>("202", "Msg deleted successfull", existeDeja);
        }
        return new ResponseCode<Boolean>("703", "Msg deleted error", existeDeja);
    }

    public ResponseCode<Article> saveArticle(Article articleAEnregistrer){
        if (articleAEnregistrer.getId() == null){
            return new ResponseCode<Article>("202", "Article created", depotArticles.save(articleAEnregistrer));
        }

        // UPDATE → vérifier existence
        boolean existeDeja = depotArticles.existsById(articleAEnregistrer.getId());
        if (!existeDeja) {
            return new ResponseCode<>("404", "Article not found", null);
        }

        Article articleSauvegarde = depotArticles.save(articleAEnregistrer);
        return new ResponseCode<>("203", "Article modified", articleSauvegarde);
    }
}
