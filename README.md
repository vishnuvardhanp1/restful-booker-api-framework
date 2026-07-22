# RESTful Booker API Automation Framework

## Project Overview

This project is an API Automation Framework developed using **Java**, **Rest Assured**, **TestNG**, and **Maven** to automate the CRUD operations of the RESTful Booker application.

The framework follows a modular and reusable design using **POJOs**, **Payload classes**, **Reusable Specifications**, **Utility classes**, and **JSON Schema Validation** for better maintainability and scalability.

---

# Tech Stack

* Java 17
* Rest Assured
* TestNG
* Maven
* Jackson Databind
* JSON Schema Validator
* Log4j2
* Allure Reports

---

# Project Features

* Authentication Token Generation
* Create Booking (POST)
* Get Booking (GET)
* Update Booking (PUT)
* Partial Update Booking (PATCH)
* Delete Booking (DELETE)
* POJO Serialization
* POJO Deserialization
* Reusable Request Specification
* Reusable Response Specification
* JSON Schema Validation
* Allure Reporting
* Log4j2 Logging
* Externalized Configuration using `data.properties`

---

# Project Structure

```text
RESTfulBookerAPIAutomation
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── utils
│   │   │       ├── AllureUtils.java
│   │   │       ├── ConfigReader.java
│   │   │       └── Utility Classes
                    data.properties
│   │   │
│   │   └── resources
│   │       
│   │       └── log4j2.xml
│   │
│   └── test
│       ├── java
│       │   ├── payload
│       │   ├── pojo
│       │   ├── specifications
│       │   └── testcases
│       │
│       └── resources
│           └── BookingSchema.json
│
├── testng.xml
├── pom.xml
├── README.md
└── .gitignore
```

---

# Package Description

### payload

Contains payload builder classes used to prepare request bodies for API operations.

### pojo

Contains request and response POJO classes used for serialization and deserialization.

### specifications

Contains reusable Request Specification and Response Specification classes.

### testcases

Contains TestNG test classes for API CRUD operations and validations.

### utils

Contains reusable utility classes such as:

* ConfigReader
* AllureUtils
* Common helper methods

### data.properties

Stores configurable values such as:

* Base URI
* API Endpoints
* Username
* Password
* Other framework configuration values

### log4j2.xml

Contains Log4j2 configuration for application logging.

### BookingSchema.json

Contains the JSON schema used for response validation.

### testng.xml

TestNG suite file used to execute the complete automation suite.

---

# Test Scenarios Covered

* Generate Authentication Token
* Create Booking
* Get Booking
* Update Booking
* Partial Update Booking
* Delete Booking
* Invalid Authentication
* Booking Not Found
* Invalid Booking ID
* Response Validation
* JSON Schema Validation

---

# Reporting

The framework supports:

* Allure Reports
* Log4j2 Console Logging

---

# How to Execute

## Clone the Repository

```bash
git clone <repository-url>
```

## Navigate to the Project

```bash
cd RESTfulBookerAPIAutomation
```

## Clean and Build

```bash
mvn clean install
```

## Execute the Test Suite

```bash
mvn test
```

Or execute using the TestNG suite:

```bash
testng.xml
```

## Generate Allure Report

```bash
allure serve allure-results
```

---

# Framework Highlights

* Modular Framework Design
* POJO-based Request & Response Handling
* Reusable Payload Classes
* Reusable Request & Response Specifications
* Externalized Configuration
* JSON Schema Validation
* Allure Reporting
* Log4j2 Logging
* Easy to Maintain and Extend

---

# Future Enhancements

* CI/CD Integration using Jenkins or GitHub Actions


---

# Author

**Vishnu Vardhan**

QA Automation Engineer

**Skills:** Java | Rest Assured | TestNG | Maven | API Automation
