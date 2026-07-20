Feature: Authentification

  Scenario: Authentification via formulaire
    Given user navigates to "http://localhost:8080/home.html" by opening Chrome
    When user enters correct "login" AND "pass" values
    Then user is directed to the homepage
