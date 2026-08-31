# Todo-List-Application-with-SpringBoot-and-Docker-Compose
# 📝 Todo List Application

A simple and responsive **Full Stack Todo List Application** built with **Spring Boot, Thymeleaf, Bootstrap, and MySQL**, then containerized using **Docker & Docker Compose** and deployed on **AWS EC2**. 🚀

This project is part of my journey **From `Hello World` to `Production`**, where the goal is to learn not only backend development but also containerization and cloud deployment.

## ✨ Features

* ➕ Create new tasks
* ✅ Mark tasks as completed/uncompleted
* 🗑️ Delete tasks
* 💾 Persistent data storage using MySQL
* 📱 Responsive UI using Bootstrap
* 🐳 Dockerized application
* 🔗 Docker Compose for application + database
* ☁️ Deployable on AWS EC2

## 🛠️ Tech Stack

* ☕ Java 21
* 🌱 Spring Boot
* 🗃️ Spring Data JPA / Hibernate
* 🎨 Thymeleaf
* 🖥️ Bootstrap
* 🐬 MySQL 8
* 🐳 Docker
* 🔗 Docker Compose
* ☁️ AWS EC2
* 📦 Maven

## 🏗️ Architecture

```text
User
  ↓
Thymeleaf + Bootstrap
  ↓
Spring Boot
  ↓
Spring Data JPA
  ↓
MySQL
```

### 🐳 Docker Architecture

```text
              Docker Compose
                    │
          ┌─────────┴─────────┐
          ↓                   ↓
     Spring Boot App       MySQL
       Port 8080           Port 3306
          │                   │
          └─────── Network ──┘
```

## 🚀 Running Locally

### 1️⃣ Clone the repository

```bash
git clone <your-repository-url>
cd todo-list
```

### 2️⃣ Build the application

```bash
./mvnw clean package
```

### 3️⃣ Start with Docker Compose

```bash
docker compose up -d --build
```

### 4️⃣ Open the application

```text
http://localhost:8080
```

## ☁️ AWS EC2 Deployment

The application can be deployed to an **AWS EC2 Ubuntu instance** using Docker and Docker Compose.

```text
Developer
    ↓
GitHub
    ↓
AWS EC2
    ↓
Docker Compose
    ↓
Spring Boot + MySQL
```

## 💡 Key Learning

The biggest learning from this project was that **building an application is only one part of the journey.**

Moving from:

`Code → Container → Cloud → Production`

introduced a completely different set of challenges around networking, environment variables, database connectivity, Docker services, and deployment. 😄

## 📂 Project Structure

```text
todo-list/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/nk/todo_list/
│   │   │       ├── controller/
│   │   │       ├── entity/
│   │   │       ├── repository/
│   │   │       └── service/
│   │   └── resources/
│   │       ├── templates/
│   │       └── application.properties
│   └── test/
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
```

## 🎯 What's Next?

This is **Episode 01/21** of my journey:

**Spring Boot → Docker → CI/CD → AI → Kubernetes → DevSecOps**

More projects, more deployment challenges, and hopefully fewer `localhost` problems. 😄🚀

---

⭐ If you find this project useful, feel free to check out the repository and explore the implementation.
