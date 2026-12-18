@api @user
Feature: User API

  @get-user-id
  Scenario: Get user by ID successfully
    Given user API is available
    When user requests user by ID "6b238cd7f714473b5d30959b"
    Then API response status code should be 200
    And response should contain user ID "6b238cd7f714473b5d30959b"

  @get-invalid-user-id
  Scenario: Get user with invalid ID
    Given user API is available
    When user requests user by ID "invalid-id"
    Then API response status code should be 400

  @post-create-user
  Scenario: Create user successfully
    Given user API is available
    When user creates a new user
    Then API response status code should be 200
    And response should contain first name "Lintang"
    And response should contain last name "QA"
    And response should contain a valid email

  @put-update-user
  Scenario: Update user successfully
    Given user API is available
    When user creates a new user
    And user updates the created user
    Then API response status code should be 200
    And response should contain updated first name "Lintangtys"

  @delete-user
  Scenario: Delete user successfully
    Given user API is available
    When user creates a new user
    And user deletes the created user
    Then API response status code should be 200
    And response should contain deleted user ID
