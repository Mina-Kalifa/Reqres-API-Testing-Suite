# Reqres API Testing Suite

A comprehensive automated testing framework designed to validate the [Reqres.in](https://reqres.in/) REST API. This suite demonstrates advanced API testing techniques including CRUD operations, authentication flows, and automated performance validation using multiple industry-standard tools.

## 🚀 Project Overview

This repository contains two distinct implementations of the testing suite:

1. **Postman & Newman:** A collection-based approach for rapid functional testing and environment management.
2. **Java & Rest Assured:** A robust, code-based automation framework utilizing TestNG and Maven for enterprise-level scalability.

## 🛠️ Tech Stack

* **Languages:** Java (JDK 22), JavaScript (Postman Scripts)
* **Frameworks:** TestNG, Rest Assured
* **Tools:** Postman, Newman (CLI Runner)
* **Reporting:** Newman HTML Reports, Maven Surefire
* **Build Tool:** Maven
* **Libraries:** Lombok, Jackson (JSON Data Binding), Hamcrest

## 📋 Key Testing Features

* **Comprehensive CRUD Validation:** Full coverage for User and Resource (Colors) management (GET, POST, PUT, PATCH, DELETE).
* **Authentication Flow:** Automated testing of registration, login, and logout processes, including token management.
* **Negative Testing:** Verification of API behavior against invalid inputs, missing fields, and non-existent resources.
* **Data-Driven Testing:** Externalized test data in JSON format to validate multiple scenarios with a single test logic.
* **Schema & Format Validation:** Strict verification of JSON response structures and data formats (e.g., ISO dates, valid emails).
* **Performance Assertion:** Automated checks ensuring response times stay within acceptable thresholds (e.g., < 500ms).

## 📂 Project Structure

```text
├── Postman/                    # Postman collections and environment files
├── newman-rest assured/
│   ├── ReqRes-API/             # Rest Assured Project
│   │   ├── src/main/java/      # API wrappers, POJO models, and Utilities
│   │   ├── src/test/java/      # TestNG test scripts
│   │   └── src/test/resources/ # Test data (JSON) and TestNG config
│   └── newman/                 # Automated HTML execution reports
└── pom.xml                     # Project dependencies

```

## ⚙️ Getting Started

### Prerequisites

* Java JDK 22
* Maven
* Node.js & Newman (for running Postman collections via CLI)

### Running Java Tests

1. **Clone the repo:**
```bash
git clone https://github.com/Mina-Kalifa/Reqres-API-Testing-Suite.git

```


2. **Execute via Maven:**
```bash
mvn test

```



### Running Postman Tests

Execute a specific collection using Newman:

```bash
newman run Postman/user-management.postman_collection.json -e Postman/New\ Environment.postman_environment.json -r html

```

## 📊 Automated Reporting

The project includes detailed execution reports:

* **Java:** Reports are generated in the `target/surefire-reports` directory after running `mvn test`.
* **Newman:** Professional HTML summaries showing iteration counts, assertion results, and response times are available in the `newman/` folder.

---

**Developed by Mina Khalifa**
*Software Quality Assurance Engineer | ITI and Ain Shams University Graduate*
