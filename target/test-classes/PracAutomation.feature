@functional 
Feature: Practice Automation website login testing 
Description: User should already have an account in Practice Automation exercise website
#Background:
@TC1 @smoke
Scenario Outline: As a user, I want to login to the Practice Automation Website with valid credentials,
so that I can use the website
Given Open the browser
And pass the PracticeAutomation website URL "<URL>"
When Enter the username "<username>"
And Enter the password "<password>"
And Click on Submit button 
Then validate Login is successful
Given Quit all browser
Examples: 
|URL                                                     |username     |password   |
|https://practicetestautomation.com/practice-test-login/ |student      |Password123|
|https://practicetestautomation.com/practice-test-login/ |student      |wijoifwjoij|
|https://practicetestautomation.com/practice-test-login/ |afijwij      |Password123|
|https://practicetestautomation.com/practice-test-login/ |student      |           |
|https://practicetestautomation.com/practice-test-login/ |             |Password123|
|https://practicetestautomation.com/practice-test-login/ |             |           |



