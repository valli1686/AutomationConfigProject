# Test Automation Configuration Manager

A Core Java project demonstrating Singleton and Builder design patterns in test automation.

## Features
- Eager Singleton configuration manager loads `config.properties` once.
- Builder creates independent test configurations using method chaining.
- Configurable browser, URL, timeout (seconds), and headless mode.
- Reference comparison demonstrates shared manager and separate test configurations.

## Structure
```text
src/
  ConfigurationManager.java
  TestConfig.java
  Main.java
config.properties
```

## Run
Install JDK 8 or later. From the project root, execute:
```sh
javac -d out src/ConfigurationManager.java src/TestConfig.java src/Main.java
java -cp out Main
```
In Eclipse or IntelliJ, use `src` as the source folder and the project root as the working directory, then run `Main.java`.

## Expected output
```text
Same instance: true

Test Configuration 1:
Browser: chrome
URL: https://www.saucedemo.com/
Timeout: 10
Headless: false

Test Configuration 2:
Browser: firefox
URL: https://www.saucedemo.com/
Timeout: 20
Headless: true

Same TestConfig object: false
```

This project manages configuration only; it does not launch browsers or require Selenium, TestNG, or Maven.
