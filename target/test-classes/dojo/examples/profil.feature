Feature: Profil utilisateur

  Scenario: Créer un profil complet
    Given je suis sur la page d'inscription
    When je remplis le formulaire avec:
      | Nom       | Dupont           |
      | Prénom    | Jean             |
      | Email     | jean@example.com |
      | Téléphone | 0612345678       |
      | Ville     | Paris            |
    Then le profil est créé avec succès
