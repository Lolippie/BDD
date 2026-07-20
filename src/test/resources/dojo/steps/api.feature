Feature: API Utilisateurs

  @api
  Scenario: Récupérer la liste des utilisateurs
    Given l'API est disponible
    When j'envoie une requête GET à "/users"
    Then le code de statut est 200
    And la réponse contient une liste d'utilisateurs

  @api
  Scenario: Créer un nouvel utilisateur
    Given l'API est disponible
    When j'envoie une requête POST à "/users" avec:
      | name  | Alice Smith       |
      | email | alice@example.com |
      | role  | admin             |
    Then le code de statut est 201
    And la réponse contient l'utilisateur créé