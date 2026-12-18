@api @tag
Feature: Tag API

  @get-tags
  Scenario: Get list of tags successfully
    Given user API is available
    When user requests list of tags
    Then API tags response status code should be 200