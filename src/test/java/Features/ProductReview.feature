Feature: product review
  validate product review functionality
  @sanity
  Scenario Outline: product review
    Given user in home page and click on login button
    When user enterd valid "<mail>" and "<pass>"
    When user search for "<product>"
    And opened product review and entered"<review>""<reviewMsg>"
    Then sucess message should be displayed and review is added successfully
     Examples:
       | mail                   | pass   | review | reviewMsg | product            |
       | mohamedahmed@gmail.com | 123456 | laptop | verygood  | laptop macBook pro |
