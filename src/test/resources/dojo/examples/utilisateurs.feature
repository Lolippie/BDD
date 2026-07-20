Feature: Gestion des utilisateurs

  Scenario: Créer un utilisateur et le retrouver
    Given la base de données est vide
    When je crée un utilisateur "Alice"
    Then l'utilisateur "Alice" existe dans la base

  Scenario: Appeler l'API utilisateur
    When j'appelle l'API GET /users
    Then je reçois une liste d'utilisateurs
