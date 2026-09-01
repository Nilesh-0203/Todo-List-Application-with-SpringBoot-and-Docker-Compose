# 📝 Full Stack Todo List Application

A full-stack **Todo List Application** built using **Spring Boot, Thymeleaf, Bootstrap, MySQL, Docker, Docker Compose, and AWS EC2**.

This was the first project in my **"From Hello World to Production"** journey, where the goal was not just to build an application, but to understand how an application moves from **local development to a containerized cloud deployment**.

---

## 🚀 Features

* ➕ **Create Todo**

  * Add new tasks to the application.

* ✏️ **Update Todo**

  * Modify existing tasks.

* ✅ **Complete Todo**

  * Mark tasks as completed.

* 🗑️ **Delete Todo**

  * Remove tasks from the application.

* 📋 **Todo Listing**

  * View all available tasks.

* 🎨 **Responsive UI**

  * Built using Thymeleaf and Bootstrap.

* 🗄️ **MySQL Database**

  * Persist todo data in a relational database.

* 🐳 **Dockerized Application**

  * Package the application into a Docker container.

* 🧩 **Docker Compose**

  * Run the Spring Boot application and MySQL database together.

* ☁️ **AWS EC2 Deployment**

  * Deploy and run the containerized application on an AWS EC2 instance.

---

## 🛠️ Tech Stack

| Technology        | Purpose                         |
| ----------------- | ------------------------------- |
| ☕ Java            | Programming language            |
| 🌱 Spring Boot    | Backend framework               |
| 🌿 Thymeleaf      | Server-side UI rendering        |
| 🎨 Bootstrap      | UI styling                      |
| 🗄️ MySQL         | Relational database             |
| 🐳 Docker         | Application containerization    |
| 🧩 Docker Compose | Multi-container management      |
| ☁️ AWS EC2        | Cloud deployment                |
| 📦 Maven          | Build and dependency management |
| 🔀 Git & GitHub   | Version control                 |

---

## 🏗️ Application Architecture

The application follows a simple **server-side rendered architecture** using Spring Boot and Thymeleaf.

```text id="q8n3k2"
                👤 User
                   │
                   ▼
        ┌─────────────────────┐
        │ Thymeleaf +         │
        │ Bootstrap           │
        │       UI            │
        └──────────┬──────────┘
                   │
                   ▼
        ┌─────────────────────┐
        │     Spring Boot     │
        │                     │
        │   Controllers       │
        │        ↓            │
        │   Service Layer     │
        │        ↓            │
        │ Repository / JPA    │
        └──────────┬──────────┘
                   │
                   ▼
        ┌─────────────────────┐
        │        MySQL        │
        │      Database       │
        └─────────────────────┘
```

---

## 🔄 Application Flow

```text id="h3v7p5"
👤 User
   ↓
🌿 Thymeleaf
   ↓
☕ Spring Boot Controller
   ↓
⚙️ Service Layer
   ↓
🗄️ Repository
   ↓
MySQL
   ↓
Repository
   ↓
Service
   ↓
Controller
   ↓
🌿 Thymeleaf
   ↓
👤 User
```

For example, when creating a Todo:

```text id="r5x2m8"
User enters Todo
       ↓
Submit Form
       ↓
Thymeleaf
       ↓
Spring Boot Controller
       ↓
Todo Service
       ↓
Todo Repository
       ↓
MySQL
       ↓
Todo Saved
       ↓
Updated Todo List
```

---

## 🐳 Docker Architecture

The application and database are containerized separately.

```text id="k4p7s2"
┌─────────────────────────────────────┐
│          Docker Compose             │
│                                     │
│  ┌───────────────────────────────┐  │
│  │      Spring Boot Container    │  │
│  │                               │  │
│  │      Todo Application         │  │
│  └───────────────┬───────────────┘  │
│                  │                  │
│                  │ Docker Network   │
│                  │                  │
│                  ▼                  │
│  ┌───────────────────────────────┐  │
│  │       MySQL Container         │  │
│  │                               │  │
│  │       Todo Database           │  │
│  └───────────────────────────────┘  │
│                                     │
└─────────────────────────────────────┘
```

Docker Compose makes it possible to start both services together.

```bash id="b6w3x1"
docker compose up -d
```

---

## 🌐 Docker Networking

One of the important concepts learned during deployment was **container-to-container communication**.

The Spring Boot application should not use `localhost` to connect to MySQL when both applications are running in separate containers.

Instead, Docker Compose provides service-name-based networking.

```text id="p9k4m2"
Spring Boot Container
        │
        │ mysql:3306
        ▼
MySQL Container
```

The database hostname is the **Docker Compose service name**.

This allows the application to communicate with the database through the Docker network.

---

## ☁️ AWS EC2 Deployment

The application was deployed to an **AWS EC2 instance** using Docker and Docker Compose.

The deployment architecture is:

```text id="n5c8r4"
                 ☁️ AWS EC2
                     │
                     ▼
             Docker Compose
                     │
            ┌────────┴────────┐
            │                 │
            ▼                 ▼
     Spring Boot          MySQL
      Container          Container
            │                 │
            └───────┬─────────┘
                    │
              Docker Network
```

The EC2 instance acts as the cloud host while Docker Compose manages the application and database containers.

---

## 🚀 Deployment Flow

```text id="x7m2q9"
💻 Local Development
        ↓
📦 Maven Build
        ↓
🐳 Docker Image
        ↓
📤 Transfer / Deploy
        ↓
☁️ AWS EC2
        ↓
🧩 Docker Compose
        ↓
🚀 Running Application
```

This project was my first practical experience moving an application from **local development to a cloud-hosted environment**.

---

## 📂 Project Structure

```text id="w4k8s3"
todo-list-application/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── todolist/
│   │   │               ├── controller/
│   │   │               ├── service/
│   │   │               ├── repository/
│   │   │               ├── model/
│   │   │               └── TodoApplication.java
│   │   │
│   │   └── resources/
│   │       ├── templates/
│   │       ├── static/
│   │       └── application.properties
│   │
│   └── test/
│
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── .gitignore
└── README.md
```

> Update the package/class names if your actual repository structure is different.

---

## ⚙️ Local Setup

### Prerequisites

Make sure you have:

* Java 17+
* Maven
* MySQL
* Docker
* Docker Compose
* Git

---

### 1. Clone the Repository

```bash id="m7v3p8"
git clone https://github.com/Nilesh-0203/Todo-List-Application-with-SpringBoot-and-Docker-Compose.git

cd Todo-List-Application-with-SpringBoot-and-Docker-Compose
```

---

### 2. Run with Maven

Configure your MySQL connection in:

```text id="q3x8m5"
src/main/resources/application.properties
```

Then run:

```bash id="c9k2r6"
./mvnw spring-boot:run
```

On Windows:

```powershell id="j5n8v2"
mvnw.cmd spring-boot:run
```

---

## 🐳 Run with Docker Compose

Build and start the application:

```bash id="t4m7x1"
docker compose up -d --build
```

Check running containers:

```bash id="v8q2k5"
docker compose ps
```

View logs:

```bash id="s6n3r9"
docker compose logs -f
```

Stop the application:

```bash id="z2k7p4"
docker compose down
```

---

## 🖥️ Access the Application

After starting the application locally, open:

```text id="h5m9x3"
http://localhost:8080
```

When deployed to AWS EC2:

```text id="f7q2k8"
http://<EC2-PUBLIC-IP>:8080
```

> Use the port configured in your Docker Compose and EC2 security group.

---

## 🗄️ Database

The application uses **MySQL** for persistent Todo storage.

Example Docker Compose configuration:

```yaml id="c8r4m1"
services:

  mysql:
    image: mysql:8
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: tododb

  todo-app:
    build: .
    depends_on:
      - mysql
```

The Spring Boot application connects to MySQL through the Docker Compose network.

For production deployments, database credentials should be provided using **environment variables or secrets** rather than committed directly to the repository.

---

## 🖼️ Screenshots

### 📝 Todo Application

![Todo Application](screenshots/home.png)

Main Todo application interface.

---

### ➕ Create Todo

![Create Todo](screenshots/create-todo.png)

Create a new Todo item.

---

### ✅ Todo List

![Todo List](screenshots/todo-list.png)

View, complete, update, and delete Todo items.

> Add your actual screenshots to the `screenshots/` directory and update the filenames if required.

---

## 🧠 Key Learning

This project taught me an important lesson:

> **Writing code is one thing. Getting it to production is a whole different story.**

Building the Todo application locally was only the beginning.

Docker introduced containerization.

Docker Compose introduced multi-container management.

AWS EC2 introduced cloud deployment.

And connecting the application and database inside containers introduced real-world networking concepts.

The complete journey became:

```text id="y6k3p8"
💻 Code
  ↓
☕ Spring Boot
  ↓
🗄️ MySQL
  ↓
🐳 Docker
  ↓
🧩 Docker Compose
  ↓
☁️ AWS EC2
  ↓
🌍 Running Application
```

---

## 📚 What I Learned

Through this project, I explored:

* Building CRUD applications with Spring Boot.
* Using Thymeleaf for server-side rendering.
* Styling applications using Bootstrap.
* Connecting Spring Boot with MySQL.
* Working with repositories and database persistence.
* Creating Docker images.
* Writing Dockerfiles.
* Running multiple services with Docker Compose.
* Understanding Docker networking.
* Connecting containers using service names.
* Managing application configuration.
* Deploying Dockerized applications to AWS EC2.
* Troubleshooting application, database, Docker, and deployment issues.

---

## 🔮 Future Improvements

Possible improvements include:

* 🔐 Spring Security authentication
* 👤 User registration and login
* 👥 User-specific Todo lists
* 📅 Due dates and reminders
* 🏷️ Todo categories and priorities
* 🔍 Search and filtering
* 📊 Dashboard and Todo analytics
* 🐳 Optimized Docker images
* ⚙️ CI/CD with GitHub Actions
* ☁️ Automated AWS deployment
* 🔒 HTTPS / SSL
* 📊 Application monitoring
* ☸️ Kubernetes deployment

---

## 🎯 Project Goal

The goal of this project was to take a simple **Todo CRUD application** and understand the first steps toward running it in a production-like environment.

### Application

**👤 User → 🌿 Thymeleaf → ☕ Spring Boot → 🗄️ MySQL**

### Deployment

**💻 Code → 🐳 Docker → 🧩 Docker Compose → ☁️ AWS EC2 → 🌍 Production**

This was the starting point of my journey from **Spring Boot development toward Docker, DevOps, Cloud, AI, Kubernetes, and DevSecOps.** 🚀

---

## 👨‍💻 Author

**Nilesh Kudale**

Java | Spring Boot | Docker | AWS | Backend Development | DevOps

---

## ⭐ Support

If you find this project useful or interesting, consider giving the repository a ⭐.

**One project down. Many more to build. 🔥**
