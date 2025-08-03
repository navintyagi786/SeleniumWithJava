Feature: Automating all the features of website

  Scenario Outline: Verify user able to logged in to the website
    Given User logged in with valid credentials "username" and "password"
    Then user clicked on Submit button

    Examples:
      | username      | password     |
      | standard_user | secret_sauce |



