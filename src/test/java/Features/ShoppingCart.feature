Feature: shopping cart
  validate that user can go to checkout or remove product in shopping cart
  @smoke
Scenario Outline:continue shopping
  Given user in home page and click on login button
  When user enterd valid "<mail>" and "<pass>"
  And open shopping cart and click on continue shopping
  Then continue shopping button should be working successfully
   Examples:
     | mail                   | pass   |
     | mohamedahmed@gmail.com | 123456 |
@smoke
  Scenario Outline: checkout button
    Given user in home page and click on login button
    When user enterd valid "<mail>" and "<pass>"
    And open shopping cart and click on checkout
    Then checkout button should be working successfully
    Examples:
      | mail                   | pass   |
      | mohamedahmed@gmail.com | 123456 |
@smoke
     Scenario Outline: remove button
       Given user in home page and click on login button
       When user enterd valid "<mail>" and "<pass>"
       And open shopping cart and click on remove
       Then remove button should be working successfully
       Examples:
         | mail                   | pass   |
         | mohamedahmed@gmail.com | 123456 |

