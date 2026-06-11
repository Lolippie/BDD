
@withdraw
Feature: ATM Withdrawal

  As a bank customer
  I want to withdraw money from an ATM
  So that I can get cash

  Background:
    Given a customer named "Lucie"
    And an ATM is available

  @success
  Scenario Outline: Successful withdrawal

    Given Lucie has a balance of <accountBalance> euros
    And the ATM contains <atmBalance> euros
    When Lucie withdraws <withdrawAmount> euros
    Then the withdrawal should be "<result>"

    Examples:
      | accountBalance | atmBalance | withdrawAmount | result  |
      | 500            | 10000      | 200            | success |

  @failure
  Scenario Outline: Failed withdrawal

    Given Lucie has a balance of <accountBalance> euros
    And the ATM contains <atmBalance> euros
    When Lucie withdraws <withdrawAmount> euros
    Then the withdrawal should be "<result>"

    Examples:
      | accountBalance | atmBalance | withdrawAmount | result  |
      | 100            | 10000      | 200            | failure |
      | 300            | 100        | 200            | failure |