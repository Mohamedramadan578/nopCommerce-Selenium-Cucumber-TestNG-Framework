Feature: user register
  validate register functionality
  Scenario Outline: register
   Given user in home page and click on register button
    When user entered "<gender>""<fname>""<lname>""<mail>""<pass>"
    Then user should register successfully
    Examples:
      | gender | fname   | lname   | mail                     | pass   |
      | male   | mohamed | ibrahim | mohamedibrahim@gmail.com | 123456 |