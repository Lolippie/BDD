Feature: Gestion des produits

  Scenario: Créer plusieurs produits
    Given je suis administrateur
    When je crée les produits suivants:
      | nom      | prix | stock |
      | Laptop   | 999  | 10    |
      | Souris   | 25   | 50    |
      | Clavier  | 75   | 30    |
    Then 3 produits sont créés