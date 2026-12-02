@api
Feature: Create a New User Account
  As an application user
  I want to create a new user
  So that the user can access the application

  Scenario: Successfully create a new user
    When I send a POST request to create a new user
    Then the user should be successfully created
    When I request the created user by username
    Then the returned user should match the created user
