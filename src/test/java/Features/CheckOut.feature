Feature: checkout
  validate checkout functionality
  @EndToEnd
  Scenario Outline: checkout
    Given user in home page and click on login button
    When user enterd invalid "<mail>" and "<pass>"
    And opened shopping cart and click on checkout
    When entered data "<fname>""<lname>""<mail>""<company>""<countary>""<state>""<city>""<address>""<zip>""<phone>"
    And complete process continue and confirm
    Then twe sucess messages should be displayed and last continue button appear
     Examples:
       | mail                   | pass   | fname   | lname | mail                   | company | countary | state | city    | address | zip   | phone       |  |
       | mohamedahmed@gmail.com | 123456 | mohamed | ahmed | mohamedahmed@gmail.com | magic   | Egypt    | Cairo | october | october | 12563 | 01029855455 |  |