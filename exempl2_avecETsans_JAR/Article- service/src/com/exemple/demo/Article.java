package com.exemple.demo;

import java.io.Serializable;

public class Article implements Serializable{
    private static final long serialVersionUID = 1L;

    private int id;
    private String designation;
    private double prix;

    //Constructeur de la classe
    public Article(int id, String designation, double prix) {
        this.id = id;
        this.designation = designation;
        this.prix = prix;
    }
    public int getId() {
        return id;
    }

    public String getDesignation() {
        return designation;
    }

    public double getPrix() {
        return prix;
    }

    @Override
    public String toString() {
        return "Article{" + "id=" + id + ", designation='" +
                designation + '\'' + ", prix=" + prix + '}';
    }
}