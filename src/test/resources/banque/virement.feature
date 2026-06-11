Feature: Account Transfer

  As a bank customer
  I want to transfer money between accounts
  So that I can manage my money safely

@checking_account @success
Scenario Outline: Transfer from a checking account with dynamic fees

  Given the following accounts exist
    | id | type            | balance |
    | 1  | Compte Courant  | 500     |
    | 2  | Compte Courant  | 200     |

  When account 1 transfers <amount> euros to account 2 with a fee of <fees> euros

  Then the transfer should be "<result>"
  And account 1 should have <final_sender> euros
  And account 2 should have <final_receiver> euros

Examples:
  | amount | fees | result  | final_sender | final_receiver |
  | 200    | 1    | success | 299          | 400            |
  | 100    | 1    | success | 399          | 300            |

  @checking_account @failure
Scenario Outline: Transfer failure from a checking account (insufficient balance)

  Given the following accounts exist
    | id | type            | balance |
    | 1  | Compte Courant  | 500     |
    | 2  | Compte Courant  | 200     |

  When account 1 transfers <amount> euros to account 2 with a fee of <fees> euros

  Then the transfer should be "<result>"
  And account 1 should have <final_sender> euros
  And account 2 should have <final_receiver> euros

Examples:
  | amount | fees | result  | final_sender | final_receiver |
  | 499    | 1    | failure | 500          | 200            |

  @saving_account @success
Scenario Outline: Transfer from a savings account with dynamic fees

  Given the following accounts exist
    | id | type           | balance |
    | 1  | Compte Epargne | 2000    |
    | 2  | Compte Courant | 500     |

  When account 1 transfers <amount> euros to account 2 with a fee of <fees> euros

  Then the transfer should be "<result>"
  And account 1 should have <final_sender> euros
  And account 2 should have <final_receiver> euros

Examples:
  | amount | fees | result  | final_sender | final_receiver |
  | 200    | 0    | success | 1800         | 700            |
  | 500    | 0    | success | 1500         | 1000           |

  @saving_account @failure
Scenario Outline: Transfer failure from savings account (insufficient balance)

  Given the following accounts exist
    | id | type           | balance |
    | 1  | Compte Epargne | 2000    |
    | 2  | Compte Courant | 500     |

  When account 1 transfers <amount> euros to account 2 with a fee of <fees> euros

  Then the transfer should be "<result>"
  And account 1 should have <final_sender> euros
  And account 2 should have <final_receiver> euros

Examples:
  | amount | fees | result  | final_sender | final_receiver |
  | 2500   | 0    | failure | 2000         | 500            |