# PetStore API Automation Framework

Automated API testing suite for the **Swagger PetStore** using **RestAssured**, **Java**, and **TestNG**.

##  Prerequisites
* **Java Development Kit (JDK)** (Version 11 or higher)
* **Maven** installed and configured

##  Project Structure
* **`src/test/java`**: Contains all TestNG test classes, POJOs, and Utility classes.
* **`src/test/resources`**: Contains static JSON payloads and environment properties.
* **`pom.xml`**: Manages project dependencies (RestAssured, TestNG, Jackson, etc.).

##  Setup
Clone the repository:

git clone https://github.com/MeryemVarli/API-Automation-PetStoreDemo.git


# **Features Tested**

* **Full CRUD Lifecycle:** End-to-End validation of **POST, GET, PUT, and DELETE** endpoints to ensure data persistence.
* **Advanced Deserialization:** Implementation of multiple parsing strategies including **POJOs, JsonPath, and TypeRef** for complex JSON structures.
* **Object-Oriented Serialization:** Using **Jackson ObjectMapper** to convert Java objects into physical JSON files for dynamic payload generation.
* **Negative Testing:** Verification of system resilience by asserting 404 Not Found and other error status codes after resource deletion.
* **Negative Testing:** Verification of system resilience by asserting 404 Not Found and other error status codes after resource deletion.


# **Framework Highlights**
* **Centralized Request Management:** Implementation of `HttpsRequests` and `ApiTestBase` to encapsulate REST Assured logic and promote code reusability.
* **Assertions:** Utilization of **Hamcrest Matchers** for readable, in-line validation of nested JSON response bodies.
* **Interactive Reporting:** Integration of **Extent Reports** to provide visual dashboards and detailed step-by-step execution logs.
* **Clean Architecture:** Strict adherence to Encapsulation and **DRY (Don't Repeat Yourself)** principles through a modular package structure.
