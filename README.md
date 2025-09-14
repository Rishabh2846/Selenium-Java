# Selenium Java Test Automation Framework

This is a comprehensive test automation framework built with Selenium WebDriver, TestNG, Cucumber BDD, and Rest Assured for both UI and API testing.

## Project Structure

```
selenium-java-framework/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/selenium/framework/
│   │           ├── api/
│   │           │   └── BaseApiTest.java
│   │           ├── core/
│   │           │   └── BaseTest.java
│   │           ├── config/
│   │           │   └── ConfigReader.java
│   │           └── utils/
│   │               └── WebDriverUtils.java
│   └── test/
│       ├── java/
│       │   └── com/selenium/framework/
│       │       ├── runners/
│       │       │   └── TestRunner.java
│       │       ├── stepdefs/
│       │       │   └── CommonStepDefs.java
│       │       └── tests/
│       │           ├── SampleTest.java
│       │           └── SampleApiTest.java
│       └── resources/
│           ├── features/
│           │   └── login.feature
│           └── config.properties
└── pom.xml
```

## Prerequisites

1. Java JDK 11 or higher
2. Maven 3.6 or higher
3. Google Chrome browser
4. Chrome WebDriver (automatically managed by WebDriverManager)

## Setup Instructions

1. Install Java:
   - Download and install Java JDK from Oracle website
   - Set JAVA_HOME environment variable
   - Add Java bin directory to system PATH

2. Install Maven:
   - Download Apache Maven
   - Extract to a directory
   - Add Maven bin directory to system PATH
   - Verify installation: `mvn -version`

3. Install Google Chrome:
   - Download and install the latest version of Google Chrome

4. Clone/Setup the Project:
   - Import as Maven project in your IDE
   - Let Maven download all dependencies

## CI/CD Integration

This project includes a GitHub Actions workflow for continuous integration and testing. The workflow:

1. Runs on every push and pull request to main/master branches
2. Sets up JDK 11 and Chrome browser
3. Builds the project and runs all tests
4. Uploads test results as artifacts
5. Generates a test report

You can view the workflow configuration in `.github/workflows/ci.yml`.

## Configuration

Before running tests, you need to modify the following configuration files:

1. `src/test/resources/config.properties`:
   ```properties
   # Update these URLs with your application URLs
   base.url=https://your-application-url.com
   api.base.url=https://your-api-url.com

   # Update these credentials
   test.username=your-username
   test.password=your-password
   ```

2. `src/test/resources/features/login.feature`:
   - Update the feature file with your application's login flow

## Running Tests

### Using Maven

Run all tests:
```bash
mvn clean test
```

Run specific test class:
```bash
mvn test -Dtest=SampleTest
```

Run specific test suite:
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Using TestNG XML

The `testng.xml` file contains test suite configuration. Modify it to include/exclude specific tests.

## Framework Components

1. **BaseTest**: Core class for WebDriver initialization
2. **WebDriverUtils**: Common Selenium operations and utilities
3. **ConfigReader**: Configuration management
4. **BaseApiTest**: Base class for API testing
5. **TestRunner**: Cucumber test runner configuration
6. **Feature Files**: BDD test scenarios

## Adding New Tests

1. **UI Tests**:
   - Create new test class extending `BaseTest`
   - Add @Test methods with test logic
   - Add to `testng.xml`

2. **API Tests**:
   - Create new test class extending `BaseApiTest`
   - Add @Test methods with Rest Assured test logic
   - Add to `testng.xml`

3. **BDD Tests**:
   - Add new feature file in `src/test/resources/features`
   - Create corresponding step definitions
   - Update `TestRunner` if needed

## Common Issues & Solutions

1. **Chrome Driver Issues**:
   - Framework uses WebDriverManager to handle driver binaries
   - Make sure Chrome browser is installed
   - Check Chrome version compatibility

2. **API Test Failures**:
   - Verify API endpoints in config.properties
   - Check API availability and authentication

3. **Dependency Issues**:
   - Run `mvn clean install -DskipTests` to update dependencies
   - Check pom.xml for any conflicts

## Maintenance

- Keep dependencies updated in `pom.xml`
- Update webdriver configurations as needed
- Maintain test data and configurations separately