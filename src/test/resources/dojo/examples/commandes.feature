Feature: Commandes

  Scenario: Calculer le total d'une commande
    Given je suis client "Alice"
    When je commande les articles suivants:
      | article | quantité |
      | Pomme   | 2        |
      | Laptop  | 1        |
    Then le total est de 1000.0 euros
