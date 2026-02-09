
# Hello Servlet

This project is a **basic Java Servlet application** that demonstrates how to:
- create a servlet using annotations
- package the application as a WAR using Maven
- deploy and run it on Apache Tomcat

The application exposes a single HTTP endpoint that returns a plain text response.

---

## Project Purpose

The goal of this project is to understand:
- how Java Servlets work
- how URL mapping is done using `@WebServlet`
- how Maven builds a WAR file
- how a WAR is deployed manually to Tomcat.

---

## What the Application Does

- Defines one servlet: `Helloservlet`
- Handles HTTP **GET** requests
- Responds with a simple text message
- Runs on **Apache Tomcat 10**

**Endpoint provided by the application**: GET /hello
**Response**: Hello Dia Hajjar

## Project Structure
hello-servlet/
├── src/
│ └── main/
│ ├── java/
│ │ └── org/example/servlet/
│ │ └── Helloservlet.java
│ └── webapp/
│ └── WEB-INF/
├── target/
│ └── hello-servlet-1.0-SNAPSHOT.war
├── pom.xml
└── README.md

## Technologies Used

- Java
- Java Servlets
- Apache Maven
- Apache Tomcat 10

---
## How It Works

- The servlet extends `HttpServlet`
- The URL mapping is defined using `@WebServlet("/hello")`
- When a GET request is sent to `/hello`, the servlet writes a plain text response
- The application is packaged as a WAR file and deployed to Tomcat

---

## Steps to Run the Project


### 1. Prerequisites
Make sure the following are installed on your machine:
- Java (JDK)
- Apache Maven
- Apache Tomcat 10

---

---
### 2. Build the Project
Open a terminal in the project root directory and run:

bash
mvn clean package
This command:
compiles the servlet
packages the application as a WAR file
The generated file will be located at: target/hello-servlet-1.0-SNAPSHOT.war

---

### 3.Start Apache Tomcat

1. Download Apache Tomcat 10 from the official website
2. Extract the downloaded archive to a directory on your computer
3. Navigate to the Tomcat `bin` directory

Wait a few seconds for Tomcat to start
Open a web browser and go to: http://localhost:8080

### 4. Deploy and Run the Application

1. Navigate to the Tomcat `webapps` directory
2. Copy the generated WAR file into the `webapps` directory
3. Start Apache Tomcat (if it is not already running)

After Tomcat has started, open a web browser and access the application using the following URL:
http://localhost:8080/hello-servlet-1.0-SNAPSHOT/hello


---

### Expected Result

The browser should display the following message:
Hello Dia Hajjar


If this message appears, the application is running correctly.
