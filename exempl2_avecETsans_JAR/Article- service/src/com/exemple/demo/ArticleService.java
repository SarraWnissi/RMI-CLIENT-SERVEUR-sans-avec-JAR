package com.exemple.demo;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface ArticleService extends Remote {
    String afficherArticle(int id) throws RemoteException;
    List<Article> listerArticles() throws RemoteException;
}