Feature: Field Marketing Email

   Scenario: Validate tcbanner section
     Given I open Fierce HTML email
     When I obtain the all text of tcbanner section
     Then I validate the text content