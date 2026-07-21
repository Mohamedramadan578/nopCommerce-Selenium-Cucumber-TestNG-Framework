Feature: User Login
  validate user login functionality
   Scenario Outline: valid login
     Given user in home page and click on login button
     When user enterd valid "<mail>" and "<pass>"
     Then user should login successfully and logout appear in homepage
     Examples:
       | mail                   | pass   |
       | mohamedahmed@gmail.com | 123456 |

  Scenario Outline: invalid login
       Given user in home page and click on login button
       When user enterd invalid "<mail>" and "<pass>"
       Then error message appear
        Examples:
          | mail                      | pass   |
          | mohamedahmed111@gmail.com | 123456 |