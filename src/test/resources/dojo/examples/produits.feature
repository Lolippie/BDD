Feature: Gestion des produits

  Scenario: Créer plusieurs produits
    Given je suis administrateur
    When je crée les produits suivants:
      | nom    | prix | stock |
      | Laptop | 999  | 10    |
      | Souris | 25   | 50    |
    Then 2 produits sont créés
