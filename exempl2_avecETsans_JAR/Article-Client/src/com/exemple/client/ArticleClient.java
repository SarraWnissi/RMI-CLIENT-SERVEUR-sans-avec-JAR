package com.exemple.client;
import com.exemple.demo.Article;
import com.exemple.demo.ArticleService;

//import demo.Article;
//import demo.ArticleService;

import java.rmi.Naming;
import java.util.List;

public class ArticleClient {
    public static void main(String[] args) {
        try {
            ArticleService service = (ArticleService) Naming.lookup("rmi://localhost:1099/ArticleService");
            // Affichage d'un article
            System.out.println(service.afficherArticle(1));
// Liste des articles
            List<Article> articles = service.listerArticles();
            articles.forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}