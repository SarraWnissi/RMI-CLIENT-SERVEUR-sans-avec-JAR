package com.exemple.demo;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

public class ArticleServiceImpl extends UnicastRemoteObject
        implements ArticleService {
    private List<Article> articles;

    protected ArticleServiceImpl() throws RemoteException {
        articles = new ArrayList<>();
        articles.add(new Article(1, "Article1", 10.0));
        articles.add(new Article(2, "Article2", 15.5));
    }

    @Override
    public String afficherArticle(int id) throws RemoteException {
        return articles.stream()
                .filter(article -> article.getId() == id)
                .findFirst()
                .map(Article::toString)
                .orElse("Article non trouvé");
    }

    @Override
    public List<Article> listerArticles() throws RemoteException {
        return articles;
    }
}