# Task Management System (Jira-like Tool)
**Made by: Kartik Kumar**

### Project Overview
During my internship at AMDOX, I worked on this Task Management Tool. It is a backend project inspired by tools like Jira. The main goal is to handle how tasks (or "issues") move from start to finish and how user profiles are managed in a system.

I used **Java** and **Spring Boot** for the logic and **Maven** to handle all the project dependencies.

---

### What I implemented:

#### 1. Workflow & Transaction Module
This is the core of the project. It manages how a task changes status.
* **Status Tracking:** I created logic to handle statuses like `OPEN`, `IN_PROGRESS`, and `DONE`.
* **Rules:** I added checks so that only certain "Roles" (like Admin or Manager) can move a task to specific stages. This prevents unauthorized changes.
* **Transactions:** Every time a status changes, it is recorded as a transaction so we can see the history of the task.

#### 2. User Profile Module
I built a module to handle user information within the organization.
* It allows updating details like **Department**, **Designation**, and **Organization Name**.
* It uses **DTOs (Data Transfer Objects)** to make sure data is passed correctly between the frontend and backend without exposing the database entities directly.

#### 3. Database Integration
* Used **Spring Data JPA** to connect the Java code to the database.
* Created **Repositories** for both Workflows and User Profiles to perform CRUD operations (Create, Read, Update, Delete).

---

### Tech Stack Used:
* **Language:** Java
* **Framework:** Spring Boot
* **Build Tool:** Maven
* **Database:** JPA / Hibernate (H2 for testing)
* **Tooling:** Lombok (to keep the code clean)

---

### How to Run:
1. Clone the repository.
2. Open it in any IDE (like IntelliJ or Eclipse).
3. Run it as a Spring Boot App.
4. The API endpoints can be tested using tools like Postman.
