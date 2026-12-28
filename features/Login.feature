Feature: RouteIQ Login and Operations Dashboard launch
As a RouteIQ user I want to log in with my organization credentials So that I can select my hub and open the operations dashboard

Background:
Given user is on the RouteIQ login page

@positive @loginhub
Scenario Outline: Valid login launches the Select operational hub page
When user enters organization code "<orgCode>"
And user enters work email "<email>"
And user enters password "<password>"
And user clicks the Sign-in button
Then hub selection page should be displayed
And "Select operational hub" heading should be shown

Examples:
| orgCode   | email                       | password       |
| MAH-LOGIX | testingteamkiaq@gmail.com   | Testing@123456 |


@negative @email
Scenario Outline: Invalid work email shows error
When user enters organization code "MAH-LOGIX"
And user enters work email "<email>"
And user enters password "Testing@123456"
And user clicks the Sign-in button
Then login form should show error "<error>"

Examples: 
| email                  | error                                |
|                        | is not allowed to be empty           |
| testingteam            | must be a valid email                |
| testingteam@           | must be a valid email                |
| @gmail.com             | must be a valid email                |
| testing team@gmail.com | must be a valid email                |
| 899293883@gmail.com    | Unable to sign in. Please try again. |
| lakshmiravi@gmail.com  | Unable to sign in. Please try again. |


@negative @password
Scenario Outline: Invalid password shows error
When user enters organization code "MAH-LOGIX"
And user enters work email "testingteamkiaq@gmail.com"
And user enters password "<password>"
And user clicks the Sign-in button
Then login form should show error "<error>"

Examples: 
| password                  | error                                     |
|                           | is not allowed to be empty                |
| wqueuqye                  | Unable to sign in. Please try again.      |
| 156365163127              | Unable to sign in. Please try again.      |
| 115tytey@%@               | Unable to sign in. Please try again.      |     
| as                        | length must be at least 6 characters long |

@negative @nohub
Scenario Outline: Invalid organization code shows no hubs and user goes back to login
When user enters organization code "<orgCode>"
And user enters work email "testingteamkiaq@gmail.com"
And user enters password "Testing@123456"
And user clicks the Sign-in button
Then hub selection page should be displayed
And no hubs available message should be shown
When user clicks on Back to Login button
Then user should be back on the login page

Examples:
| orgCode     |
| 6316153     |
| ABC-XYZ     |
| ueui@@131   |



@positive @hub
Scenario Outline: user selects a hub and launches the Operations dashboard
When user enters organization code "<orgCode>"
And user enters work email "<email>"
And user enters password "<password>"
And user clicks the Sign-in button
Then hub selection page should be displayed
When user selects the hub "<hubName>"
And user clicks on Launch Operations Dashboard button
Then Operations dashboard should be launched
And selected hub "<hubName>" should be shown on the dashboard


Examples:
| orgCode   | email                     | password       | hubName              |
| MAH-LOGIX | testingteamkiaq@gmail.com | Testing@123456 | Bhiwandi central hub |
| MAH-LOGIX | testingteamkiaq@gmail.com | Testing@123456 | Pallavaram           |
          
@positive @primaryhub
Scenario Outline: Primary hub shows the PRIMARY badge and is selected by default
When user enters organization code "<orgCode>"
And user enters work email "<email>"
And user enters password "<password>"
And user clicks the Sign-in button
Then hub selection page should be displayed
And PRIMARY badge should be displayed
And primary hub radio button should be selected by default


Examples:
| orgCode | email | password | hubName |
| MAH-LOGIX | testingteamkiaq@gmail.com | Testing@123456 | Bhiwandi central hub |









@negative @blankfields
Scenario Outline: Blank mandatory field shows required message
When user enters organization code "<orgCode>", work email "<email>" and password "<password>"
And user clicks the Sign-in button
Then "Please fill out this field." message should be shown
When user clicks outside the field
Then "<error>" error should be shown

Examples:
|field             | orgCode   | email                     | password    | error                         |
|Organization code |           | testingteamkiaq@gmail.com | Test@123456 | Organization Code is required |
