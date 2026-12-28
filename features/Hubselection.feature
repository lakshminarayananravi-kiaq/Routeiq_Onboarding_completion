Feature: RouteIQ-Select Opersational hub as RouteIQ user

Background:
Given user is on the RouteIQ login page
When user enters organization code "MAH-LOGIX"
And user enters work email "testingteamkiaq@gmail.com"
And user enters password "Testing@123456"
And user clicks the Sign-in button
Then hub selection page should be displayed


@positive @hub
Scenario Outline: user selects a hub and launches the Operations dashboard
When user selects the hub "<hubName>"
And user clicks on Launch Operations Dashboard button
Then Operations dashboard should be launched
And selected hub "<hubName>" should be shown on the dashboard

Example:
| hubName              |
| Bhiwandi central hub |
| Pallavaram           |

@positive @primaryhub
Scenario: Primary hub shows the PRIMARY badge and is selected by default
And PRIMARY badge should be displayed
And primary hub radio button should be selected by default


@negative @hubsignout
Scenario: user signs out from the hub selection page
When user clicks on Signed out link
Then user should be back on the login page

@negative @hubsignoutbrowser
Scenario: user cannot return to the hub page with browser back after signing out
When user clicks on Signed out link
And user clicks the browser back button
Then user should be back on the login page

@negative @hubrefresh
Scenario: Refreshing the hub selection page keeps the user signed in
When user refreshes the page
Then hub selection page should be displayed
And only one hub should be selected by default



