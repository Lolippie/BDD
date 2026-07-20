Feature: Commandes multiples

  Scenario Outline: Commander différents paniers
    Given je suis client "<type>"
    When je commande les articles suivants:
      | article    | quantité |
      | <article1> | <qte1>   |      
      | <article2> | <qte2>   |      
    Then le total est de <total> euros
    
    Examples:
      | type     | article1 | qte1 | article2 | qte2 | total |
      | Standard | Pomme    | 2    | Banane   | 3    | 5.50  |
      | Premium  | Laptop   | 1    | Souris   | 2    | 1049  |