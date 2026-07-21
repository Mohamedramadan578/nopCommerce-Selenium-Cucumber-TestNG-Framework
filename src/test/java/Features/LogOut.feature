Feature: logout
  validate user logout functionality
 Scenario Outline: logout
   Given user in home page and click on login button
   When  user enterd valid "<mail>" and "<pass>"
   And click on logout button
   Then login button should be visible
   Examples:
     | mail                   | pass   |
     | mohamedahmed@gmail.com | 123456 |