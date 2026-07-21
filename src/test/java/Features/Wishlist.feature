Feature: wishlist
  validate that user can add to cart in wishlist or remove item
   Scenario Outline: remove product
     Given user in home page and click on login button
     When user enterd valid "<mail>" and "<pass>"
     And opened wishilst and removed product
     Then product should removed in wishlist successfully
     Examples:
       | mail                   | pass   |
       | mohamedahmed@gmail.com | 123456 |


     Scenario Outline: add to cart
       Given user in home page and click on login button
       When user enterd valid "<mail>" and "<pass>"
       And opened wishilst and added product to cart
       Then product should added to cart  successfully
       Examples:
         | mail                   | pass   |
         | mohamedahmed@gmail.com | 123456 |

