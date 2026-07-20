Feature: Gestion des utilisateurs

  @database @cleanup
  Scenario: Créer un utilisateur
    Given la base de données est vide
    When je crée un utilisateur "Alice"
    Then l'utilisateur "Alice" existe dans la base

  @api
  Scenario: Appeler l'API utilisateur
    When j'appelle l'API GET /users
    Then je reçois une liste d'utilisateurs