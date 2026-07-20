Feature: Gestion du panier

  Scenario: Ajouter plusieurs articles au panier
    Given je suis sur la page d'accueil
    When j'ajoute les articles suivants au panier:
      | Pomme  |
      | Banane |
      | Orange |
    Then le panier contient 3 articles
