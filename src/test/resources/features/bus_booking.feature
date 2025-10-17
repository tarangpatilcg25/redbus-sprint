Feature: Booking
In redbus site, the landing page allows the visitor to check buses and book

  Scenario: Search for buses from hyderabad to kolhapur
    Given I am on homepage
    And source is "Lakdikapul"
    And destination is "Kolhapur"
    And date is "21"
    When I search for buses
    Then I should get list of buses

  Scenario: Blank source and destination
    Given I am on homepage
    And source is "null"
    And destination is "null"
    When I search for buses
    Then I should get toast saying "Please enter source and destination"

  Scenario: Book a seat
    Given I am on results page
    When I select the bus "Nakoda"
    And I select seat "4U"
    And I select boarding point "Lakdi Ka Pool"
    And I select dropping point "Kawala Naka"
    And I enter details from datasheet row 0
    Then I should be redirected to payment

  Scenario: Book another seat
    Given I am on results page
    When I select the bus "IntrCity"
    And I select seat "2UA"
    And I select boarding point "Lakdikapool"
    And I select dropping point "Kawala Naka"
    And I enter details from datasheet row 1
    Then I should be redirected to payment




