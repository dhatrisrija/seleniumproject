Feature: OrangeHRM Login page
Scenario Outline: Successsful login with valid credentials

When user enter "<username>" and "<password>"
And clicks on login button
Then user should be in home page and dashboard should displayed
Examples:
| username | password |
| Admin | admin123 |

Scenario Outline: Unsuccesssful login with invalid credentials

When user enter "<username>" and "<password>"
And clicks on login button
Then user should be see the error message
Examples:
| username | password |
| admin | 123@admin |

Scenario Outline: Login without entering credentials
When clicks on login button
Then user should see the required fields error message





