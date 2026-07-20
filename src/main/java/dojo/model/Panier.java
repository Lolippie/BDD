package dojo.model;

import java.util.ArrayList;
import java.util.List;

public class Panier {

    private List<String> articles = new ArrayList<>();

    public void ajouter(String article) {
        articles.add(article);
        System.out.println("Article ajouté : " + article);
    }

    public List<String> getArticles() {
        return articles;
    }
}