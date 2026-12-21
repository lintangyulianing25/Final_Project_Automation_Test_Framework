@web @regis
Feature: Register

  @valid-regis
  Scenario: Register using valid username and password
    Given user is on demoblaze page for register
    When user click signup menu
    And user input register username with "lintang_1238a81f2c9d"
    And user input register password with "lintang11"
    And user click signup button
    Then user able to see register success message "Sign up successful."

  @invalid-regis
  Scenario: Register using already username
    Given user is on demoblaze page for register
    When user click signup menu
    And user input register username with "lintang11"
    And user input register password with "lintang11"
    And user click signup button
    Then user able to see register success message "This user already exist."

  @boundary-regis
  Scenario: Register using empty username and password
    Given user is on demoblaze page for register
    When user click signup menu
    And user input register username with ""
    And user input register password with ""
    And user click signup button
    Then user able to see register success message "Please fill out Username and Password."
