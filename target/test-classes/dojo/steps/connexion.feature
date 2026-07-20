@authentification @critique
Feature: Connexion utilisateur
  
  En tant qu'utilisateur enregistré
  Je veux pouvoir me connecter à l'application
  Afin d'accéder à mon espace personnel
  
  Règles métier:
  - L'email doit être valide et enregistré
  - Le mot de passe doit correspondre
  - Après 3 échecs, le compte est temporairement bloqué (15 min)
  - Une session expire après 30 minutes d'inactivité
  
  Contexte:
    Given les utilisateurs suivants existent:
      | email               | password   | statut |
      | alice@example.com   | Pass123!   | actif  |
      | bob@example.com     | Secret456! | actif  |
      | charlie@example.com | Test789!   | bloqué |

  @smoke @happy-path
  Scenario: Connexion réussie avec des identifiants valides
    Given je suis sur la page de connexion
    When je saisis "alice@example.com" comme email
    And je saisis "Pass123!" comme mot de passe
    And je clique sur "Se connecter"
    Then je suis redirigé vers le tableau de bord
    And je vois le message "Bienvenue Alice"
    And ma session est active pour 30 minutes

  @sécurité
  Scenario: Échec de connexion avec mot de passe incorrect
    Given je suis sur la page de connexion
    When je saisis "alice@example.com" comme email
    And je saisis "MauvaisMotDePasse" comme mot de passe
    And je clique sur "Se connecter"
    Then je reste sur la page de connexion
    And je vois le message d'erreur "Identifiants incorrects"