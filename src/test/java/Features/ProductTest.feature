Feature: product test
  validate add to cart and add to wishlist functionality
  @regression
  Scenario Outline: add to cart
    Given user in home page and click on login button
    When user enterd valid "<mail>" and "<pass>"
    When user search for "<product>"
    And click on product details and add product to cart
    Then product should add to cart successfully
    Examples:
      | mail                   | pass   | product            |  |
      | mohamedahmed@gmail.com | 123456 | laptop macBook pro |  |
  @regression
    Scenario Outline: add to wishlist
      Given user in home page and click on login button
      When user enterd valid "<mail>" and "<pass>"
      When user search for "<product>"
      And click on product details and add product to wishlist
      Then product should add to wishlist successfully
      Examples:
        | mail                   | pass   | product            |  |
        | mohamedahmed@gmail.com | 123456 | laptop macBook pro |  |
