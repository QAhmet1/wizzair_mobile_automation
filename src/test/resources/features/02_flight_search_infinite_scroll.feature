@fare_finder @infinite_scroll
Feature: Flight Search Infinite Scroll

  Scenario: Search from Tirana and find Larnaca via infinite scroll
  Given I am on the Home Page
  When I search for flights from "Tirana" in Fare Finder
  And I scroll down the results to find "Larnaca"
  Then I should verify that "Larnaca" is visible on the list

