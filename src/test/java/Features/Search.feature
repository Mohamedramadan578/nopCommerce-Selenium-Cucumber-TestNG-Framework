Feature: search
  validate search functionality
  @sanity
  Scenario Outline: search
    Given user in home page
    When user search for "<product>"
    Then product should appear
    Examples:
      | product            |  |
      | laptop macBook pro |  |