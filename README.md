============================================================
# **Overview of Project acceptance-testing:**
============================================================
Technologies:

* Name Version
* Java 17
* Maven 3.8.1
* TestNG 7.11.0
* Selenium 4.32.0
* Cucumber 7.22.0
* Lombok 1.18.38
* PDFBox 2.0.27
* XChart 3.8.0
* SnakeYAML 2.0
* JSoup 1.15.3
* Gson 2.9.0
* MongoDB Java Driver 3.0.4
* Commons IO 2.14.0
* Commons Lang3 3.12.0
* JavaFaker 1.0.2
* Log4j 1.2.17
* JSON 20231013
* Log4j Core 2.23.1
* Logback Classic 1.5.18
* Log4j Slf4j Impl 2.23.1
* Apache POI 4.1.1
* ExtentReports Cucumber7 Adapter 1.14.0
* Cluecumber Report Plugin 2.9.4
* Awaitility Proxy 3.1.1
* PostgreSQL Driver 42.7.2
* Jackson Core 2.16.1
* Jackson Annotations 2.16.1
* Jackson Databind 2.16.1
* Mockito All 1.9.5
* Guava 31.1-jre
* ExtentReports 5.1.0
* Maven Cucumber Reporting 5.7.0
* Axe-Core Selenium 4.6.0
* Selenium Devtools v102 4.4.0
* Gson 2.10.1
* Cucumber Picocontainer 7.22.0
* Docker Compose 2
* Selenium Hub 4.1.0-prerelease-20211105
* Selenium Node Chrome 4.1.0-prerelease-20211105
* Selenium Node Chrome Debug 3.141.59-zinc
* Selenium Node Firefox 4.1.0-prerelease-20211105
* Selenium Node Firefox Debug latest

============================================================
## **Detailed project folders description:**
============================================================
C:\Users\benaz\Desktop\LocalRepos\acceptance-testing
├── .idea - IntelliJ IDEA project settings
│ └── inspectionProfiles - IntelliJ IDEA inspection profiles
├── testNG-Cucumber - TestNG and Cucumber configuration files
└── src - Source code and resources
└── test - Test code and resources
├── resources - Test resources
│ ├── config - Configuration files for different environments
│ ├── testData - Test data
│ │ ├── excelFiles - Excel files containing test data
│ │ └── jsonFiles - JSON files containing test data
│ └── features - Cucumber feature files
│ ├── Add-To-Cart - Feature files for adding items to the cart
│ ├── CheckoutProcess - Feature files for the checkout process
│ ├── Login-Logout - Feature files for login and logout functionality
│ ├── Product-Display-Page-With-Different-Sort-Options - Feature files for product display and sorting
│ └── End-To-End-And-Miscellaneous - Feature files for end-to-end and miscellaneous tests
│ ├── e2e - Feature files for end-to-end tests
│ └── miscellaneous - Feature files for miscellaneous tests
└── java - Java source code for tests
├── testData - Java classes for test data
└── com - Package containing test code
└── saucedemo - Package containing test code
├── annotations - Custom annotations for test methods
├── configReader - Classes for reading configuration files
│ └── DataProviders - Data providers for TestNG tests
├── constants - Constants used in the project
│ └── constants - Constants used in the project
├── enums - Enumerations used in the project
├── exceptions - Custom exceptions for the project
├── factories - Factories for creating objects
├── helperUtilities - Helper utilities for various tasks
│ ├── Actions - Helper classes for performing actions
│ │ ├── actiondriver - Action driver classes
│ │ └── actioninterface - Action interface
│ ├── alert - Helper classes for handling alerts
│ ├── assertion - Helper classes for assertions
│ ├── assertors - Helper classes for asserting specific conditions
│ ├── button - Helper classes for interacting with buttons
│ ├── checkBox - Helper classes for interacting with checkboxes
│ ├── database - Helper classes for interacting with databases
│ ├── date - Helper classes for handling dates and times
│ ├── dropdown - Helper classes for interacting with dropdowns
│ ├── elements - Helper classes for interacting with elements
│ ├── emailGen - Helper classes for generating emails
│ ├── excel - Helper classes for working with Excel files
│ ├── extractor - Helper classes for extracting data
│ ├── faker - Helper classes for generating fake data
│ ├── file - Helper classes for working with files
│ ├── frame - Helper classes for handling frames
│ ├── generic - Generic helper classes
│ ├── get - Helper classes for getting values
│ ├── globalVar - Helper classes for managing global variables
│ ├── grid - Helper classes for interacting with grids
│ ├── HyperLink - Helper classes for interacting with hyperlinks
│ ├── inputFields - Helper classes for interacting with input fields
│ ├── javaScream - Helper classes for using JavaScript
│ ├── javaScript - Helper classes for using JavaScript
│ ├── json - Helper classes for working with JSON files
│ ├── links - Helper classes for working with links
│ ├── logger - Helper classes for logging
│ ├── navigation - Helper classes for navigation
│ ├── number_StringGen - Helper classes for generating numbers and strings
│ ├── pageException - Helper classes for handling page exceptions
│ ├── pageLoad - Helper classes for checking page load
│ ├── pdf - Helper classes for working with PDF files
│ ├── processFiles - Helper classes for processing files
│ ├── radioButton - Helper classes for interacting with radio buttons
│ ├── resource - Helper classes for working with resources
│ ├── select - Helper classes for working with selects
│ ├── string - Helper classes for working with strings
│ ├── textBox - Helper classes for interacting with text boxes
│ ├── wait - Helper classes for waiting
│ ├── webElement - Helper classes for working with WebElements
│ └── window - Helper classes for handling windows
├── interfaces - Interfaces used in the project
├── model - Model classes for the project
│ └── model - Model classes for the project
│ └── employer - Model classes for employer-related data
├── pages - Page object models for the project
│ └── general - General page object models
├── reportingTestData - Test data for reporting
├── runners - Test runners for Cucumber tests
├── steps - Cucumber step definitions
├── userTestData - Test data for users
├── utils - Utility classes for the project
├── webdriverutilities - WebDriver utilities
└── webelementdata - Data classes for WebElements

============================================================
**Full Business logic:**
============================================================

1. Login-Logout: This feature tests the login and logout functionality of the application.
2. Add-To-Cart: This feature tests the functionality of adding items to the cart.
3. CheckoutProcess: This feature tests the checkout process of the application.
4. Product-Display-Page-With-Different-Sort-Options: This feature tests the product display page and its sorting
   options.
5. End-To-End-And-Miscellaneous: This feature tests end-to-end functionality and miscellaneous tests.

============================================================
**Dependency management:**
============================================================
Maven is used for dependency management.

Notes:
The project uses a combination of TestNG and Cucumber for testing. It also includes a number of helper utilities for
various tasks, such as handling alerts, assertions, and working with elements.

All endpoints/All events the project exposes and listens:
The project does not expose any endpoints or events. It is a test automation project that interacts with an external
application.

============================================================
**All downstream services**
============================================================
Sauce Demo Application: The application being tested.
PostgreSQL Database: Used for storing test data.
Elasticsearch: Used for indexing and searching test data.
Kibana: Used for visualizing and analyzing test data.
Chrome Browser: Used for running tests on Chrome.
Firefox Browser: Used for running tests on Firefox.
Git Repository: The project is hosted on GitHub at https://github.com/azetaben/acceptance-testing.git.

## All upstream services

Frontend Application: The application that uses the test automation project.
Testing
Dependencies:
TestNG
Cucumber
Selenium
Lombok
PDFBox
XChart
SnakeYAML
JSoup
Gson
MongoDB Java Driver
Commons IO
Commons Lang3
JavaFaker
Log4j
JSON
Log4j Core
Logback Classic
Log4j Slf4j Impl
**Apache POI**
ExtentReports Cucumber7 Adapter
Cluecumber Report Plugin
Awaitility Proxy
PostgreSQL Driver
Jackson Core
Jackson Annotations
Jackson Databind
Mockito All
Guava
**ExtentReports**
Maven Cucumber Reporting
Axe-Core Selenium
Selenium Devtools v102
Gson
Cucumber Picocontainer

**Summary of Found Test Flows:**
Login and Logout
Add items to the cart
Checkout process
Product display and sorting
End-to-end testing
Miscellaneous tests
Fixtures Storages:
Excel files
JSON files

**Useful to know:**
The project uses a data-driven approach to testing, where test data is stored in Excel and JSON files.
The project uses a number of helper utilities to make testing easier, such as classes for handling alerts, assertions,
and working with elements.
The project uses ExtentReports for reporting test results.

## Setting Up the Development Environment

Install Java: Download and install the latest version of Java
from https://www.oracle.com/java/technologies/javase-downloads.html.
Install Maven: Download and install Maven from https://maven.apache.org/.
Install IntelliJ IDEA: Download and install IntelliJ IDEA from https://www.jetbrains.com/idea/.
Install Docker: Download and install Docker from https://www.docker.com/products/docker-desktop.
Install Elasticsearch: Download and install Elasticsearch from https://www.elastic.co/downloads/elasticsearch.
Install Kibana: Download and install Kibana from https://www.elastic.co/downloads/kibana.
Install Chrome: Download and install Chrome from https://www.google.com/chrome/.
Install Firefox: Download and install Firefox from https://www.mozilla.org/en-US/firefox/new/.
Install Git: Download and install Git from https://git-scm.com/downloads.
Clone the project: Clone the project from the repository using Git.
Import the project into IntelliJ IDEA: Import the project into IntelliJ IDEA.
Configure Maven: Configure Maven in IntelliJ IDEA.
Configure Docker: Configure Docker in IntelliJ IDEA.
Configure Elasticsearch: Configure Elasticsearch.
Configure Kibana: Configure Kibana.
Start Elasticsearch and Kibana: Start Elasticsearch and Kibana.
Run the tests: Run the tests using Maven.
Running the Project in the Development Environment
Build the project: Build the project using Maven:

mvn clean install
Run the tests: Run the tests using Maven:
mvn test
Run the tests in parallel: Run the tests in parallel using Maven:
mvn test -Dtest.threadcount=2
Run the tests with a specific profile: Run the tests with a specific profile using Maven:
mvn test -PRegression
Run the tests with a specific tag: Run the tests with a specific tag using Maven:
mvn test -Dcucumber.options="--tags @Smoke"
Run the tests using Docker Compose: Run the tests using Docker Compose:
docker-compose up -d
Run the tests using Docker Compose in detached mode: Run the tests using Docker Compose in detached mode:
docker-compose up -d

Stop the Docker Compose containers: Stop the Docker Compose containers:
docker-compose down

Prerequisites
docker-compose up -d
Start the Docker Compose containers.

**Execution Instructions**

Local:
mvn clean install
mvn test

Parallel:
mvn clean install
mvn test -Dtest.threadcount=2

Specific Profile:
mvn clean install
mvn test -PRegression

Specific Tag:
mvn clean install
mvn test -Dcucumber.options="--tags @Smoke"

Docker Compose:
docker-compose up -d

Sequence diagrams for each API/event with all downstream dependencies and data details:
The project does not expose any APIs or events. It is a test automation project that interacts with an external
application.

Viewing the logs and reports:
To view the logs and reports generated by the project, navigate to the following directories:

1. logs/automation.out
   2a. cucumber_report/cucumber.html
   2b. extent-report/reports_/ <Date>/Extent.html
   2c. extent-report/reports_/ <Date>/Spark/ExtentSpark.html
2. target/site/cluecumber-report/
3. target/surefire-reports/index.html
4. target/test-output/emailable-report.html
5. target/test-output/html/index.html
6. target/test-output/junitreports/index.html
7. target/test-output/logs/log.txt
8. target/test-output/reports/report.html
9. target/test-output/screenshots/