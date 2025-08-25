# SwagLabs Login Test Automation
==========================

A Selenium WebDriver-based test automation suite for validating login functionality on Sauce Labs' demo application.


## Table of Contents
-----------------

* [Overview](#overview)
* [Prerequisites](#prerequisites)
* [Setup Instructions](#setup-instructions)
* [Test Features](#test-features)
* [Running the Tests](#running-the-tests)
* [Expected Results](#expected-results)
* [Known Limitations](#known-limitations)
* [Future Enhancements](#future-enhancements)
* [Contributing](#contributing)
* [License](#license)

## Overview
--------

This test automation project provides a basic implementation for verifying login functionality on the Sauce Labs demo site ([www.saucedemo.com](http://www.saucedemo.com)). The project uses Selenium WebDriver with ChromeDriver for browser automation and follows a Page Object Model pattern for better maintainability.


## Prerequisites
--------------

Before running the tests, ensure you have:

### Required Software

* Java Development Kit (JDK) 8 or higher
* Chrome browser installed
* Maven build tool (for dependency management)

### Project Dependencies

The project requires the following dependencies:

```xml
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>4.x.x</version>
</dependency>
```

## Setup Instructions
-------------------

1. Clone the repository:
   ```bash
git clone https://your-repo-url.git
```
2. Navigate to the project directory:
   ```bash
cd swaglabs-login-test
```
3. Build the project:
   ```bash
mvn clean compile
```

## Test Features
--------------

The test suite currently implements:

* Navigation to Sauce Labs login page
* Login functionality verification
* Product page validation
* Basic pass/fail reporting

Test Structure:
```java
public class SwagLabs_Login_Test {
    private static final WebDriver browser = new ChromeDriver();
    private static final LoginPage loginRepo = new LoginPage(browser);
    private static final HomePage homeRepo = new HomePage(browser);
    
    // Test execution logic
}
```

## Running the Tests
------------------

Execute the tests using Maven:
```bash
mvn test
```
Or run directly from your IDE by executing the `main` method in `SwagLabs_Login_Test`.

## Expected Results
-----------------

The test suite performs two main validations:

1. Navigation verification
    * Confirms successful navigation to the login page
    * Displays Pass/Fail status

2. Login validation
    * Attempts login with valid credentials
    * Verifies product page accessibility
    * Shows Pass/Fail result

Example Output:
```
Test Steps                                    | Pass/Fail 
----------------------------------------------------------------------
Successfully navigate to swagLabs login page: Pass
Successfully login to the swagLabs product page: Pass
```

## Known Limitations
-------------------

* Currently uses hardcoded credentials
* Basic error handling
* Fixed wait times
* Limited test coverage
