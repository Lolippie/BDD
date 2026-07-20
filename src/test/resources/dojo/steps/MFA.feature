@module:authentification
@priority:haute
@jira:AUTH-123
@version:2.5.0
Feature: Authentification multi-facteurs (MFA)
  
  @mfa @sécurité @smoke
  Scenario: Activation du MFA par SMS
    Given je suis connecté en tant que "alice@example.com"
    And je suis sur la page "Paramètres de sécurité"
    When j'active l'authentification à deux facteurs
    And je choisis "SMS" comme méthode
    And je saisis mon numéro "+33612345678"
    Then je reçois un code de vérification par SMS
    And le MFA est activé sur mon compte