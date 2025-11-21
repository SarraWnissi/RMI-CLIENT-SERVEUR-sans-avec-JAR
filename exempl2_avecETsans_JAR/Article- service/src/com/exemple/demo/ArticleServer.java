package com.exemple.demo;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class ArticleServer {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            ArticleService service = new ArticleServiceImpl();
            Naming.rebind("rmi://localhost:1099/ArticleService",
                    service);
            System.out.println("Service Article démarré");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}