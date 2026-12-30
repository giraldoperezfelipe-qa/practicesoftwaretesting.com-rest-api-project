# Practice Software Testing – API Rest Java Framework

An end-to-end test automation framework built with **Java**, **REST Assured**, **JUnit**, and **Maven** targeting the [Practice Software Testing](https://practicesoftwaretesting.com/) demo e-commerce application.
<img width="1812" height="412" alt="image" src="https://github.com/user-attachments/assets/164c4483-3f6c-4816-afdb-e045edac81b0" />
<img width="1917" height="876" alt="Screenshot 2026-12-30 000302" src="https://github.com/user-attachments/assets/ce048f5f-8f7c-4568-b84b-43bcc845c961" />



## 🚀 Features

1. **API REST Assured:** Fluent, maintainable HTTP request/response validation covering: requests, JSON payloads with Jackson serialization, response deserialization with POJOs, response status code checks, and response body checks sometimes with custom matchers.
2. **Data-Driven Testing:** Externalized test data handling and parameterized test execution.
3. **Allure Reporting:** Complete test execution reports with attached request/response logs, and step-by-step execution details.

## 🛠️ Prerequisites

Make sure the following tools are installed and configured on your machine:

1. **Java JDK (version 17 or higher — e.g., Java 21 / 25):**
   - Download and install the JDK.
   - Set the `JAVA_HOME` environment variable pointing to your JDK installation directory (e.g., `C:\Program Files\Java\jdk-25`) and add `%JAVA_HOME%\bin` to your `Path`.

2. **Apache Maven:**
   - Download and extract Apache Maven (e.g., to `C:\Tools\apache-maven-3.10.2`).
   - Configure `MAVEN_HOME` and add it to your user `Path` in **PowerShell**:

     ```powershell
     [Environment]::SetEnvironmentVariable("MAVEN_HOME", "C:\Tools\apache-maven-3.10.2", "User")
     $currentPath = [Environment]::GetEnvironmentVariable("Path", "User")
     [Environment]::SetEnvironmentVariable("Path", "$currentPath;%MAVEN_HOME%\bin", "User")
     ```

   - Restart your terminal and verify both installations:

     ```powershell
     java -version
     mvn -version
     ```

3. **Java-Compatible IDE:**
   - **IntelliJ IDEA** (recommended)
   - **Eclipse**
   - **Visual Studio Code** with the **Extension Pack for Java**

4. **Allure Commandline** *(required to view HTML reports)*:
   - Install via Node.js/npm (or Scoop/Homebrew):

     ```bash
     npm install -g allure-commandline
     ```

## 📦 Installation & Setup

1. **Clone the repository:**

   ```bash
   git clone <REPO_LINK>
   cd practicesoftwaretesting-selenium-java-framework

## 🏃‍♂️ Running Tests 
1. **Run all tests**
```bash
mvn clean verify
```

2. **Run a specific test class**
```bash
mvn clean verify -Dtest=LoginTest
```

## 📊 Allure Reporting
**Generate and open the Allure report**
```bash
allure serve target/allure-results
```
