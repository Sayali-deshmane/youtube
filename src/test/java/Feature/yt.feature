Feature: youtube feature
  Scenario: Sc1-youtube functionality
    Given user is on youtube page
    When enter a text latest song
    And wait for 3 second
    And click on search button
    Then latest song display
    And wait for 3 second
    And get text of that song