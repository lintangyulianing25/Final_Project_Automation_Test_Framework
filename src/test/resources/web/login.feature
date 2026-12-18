@web @login
Feature: Login

  @valid-login
  Scenario: Login using valid email and password
    Given user is on demoblaze page
    When user click login menu
    And user input username with "lintang_1236"
    And user input password with "lintang000"
    And user click login button
    Then user is on homepage

  @invalid-login
  Scenario: Login using invalid email and password
    Given user is on demoblaze page
    When user click login menu
    And user input username with "lintang_1236"
    And user input password with "invalid"
    And user click login button
    Then user able to see error message "Wrong password."

  @boundary-login
  Scenario: Login using empty username and password
    Given user is on demoblaze page
    When user click login menu
    And user input username with ""
    And user input password with ""
    And user click login button
    Then user able to see error message "Please fill out Username and Password."