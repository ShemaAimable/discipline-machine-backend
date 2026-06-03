# 🤖 Discipline Machine AI - Backend

[![Java](https://img.shields.io/badge/Java-21-007396.svg)](https://www.oracle.com/java/technologies/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-6DB33F.svg)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1.svg)](https://www.postgresql.org/)
[![Render](https://img.shields.io/badge/Render-Deployed-46E3B7.svg)](https://render.com)

## 📌 Overview

Discipline Machine AI is a full-stack productivity application that helps users build consistent habits through AI-powered coaching, focus planning, and behavioral tracking.

**Live API:** [https://discipline-machine-backend.onrender.com/api/auth/test](https://discipline-machine-backend.onrender.com/api/auth/test)

## 🎯 Features

### Backend APIs
- ✅ **User Authentication** - Register/Login with JWT
- ✅ **Habit Management** - Create, track, and toggle habits with streak counting
- ✅ **AI Focus Plan** - Generate personalized daily schedules
- ✅ **AI Chat Coach** - Motivational and accountability coaching
- ✅ **Database Integration** - PostgreSQL with JPA/Hibernate

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 21 | Core language |
| Spring Boot | 3.2.0 | REST API framework |
| Spring Data JPA | - | Database ORM |
| PostgreSQL | 16 | Production database |
| Maven | - | Dependency management |
| Docker | - | Containerization |

## 🚀 API Endpoints

### Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Create new user account |
| POST | `/api/auth/login` | Login existing user |
| GET | `/api/auth/test` | Health check |

### Habits
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/habits/{userEmail}` | Get all user habits |
| POST | `/api/habits/{userEmail}` | Create new habit |
| PUT | `/api/habits/{habitId}/toggle/{userEmail}` | Toggle habit completion |
| DELETE | `/api/habits/{habitId}/{userEmail}` | Delete habit |

### AI Features
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/ai/focus-plan` | Generate AI focus plan |
| POST | `/api/ai/chat` | AI coaching chat |

## 📂 Project Structure
discipline-machine-backend/
├── src/main/java/discipline_machine_backend/
│ ├── controller/ # REST API endpoints
│ ├── service/ # Business logic
│ ├── repository/ # Database operations
│ ├── entity/ # JPA entities
│ ├── dto/ # Data transfer objects
│ └── config/ # Configuration classes
├── src/main/resources/
│ └── application.properties
├── Dockerfile
└── pom.xml

text

## 🏗️ Local Development

### Prerequisites
- Java 21 or higher
- PostgreSQL 16
- Maven

### Setup Instructions

1. **Clone the repository**
```bash
git clone https://github.com/ShemaAimable/discipline-machine-backend.git
cd discipline-machine-backend
Create PostgreSQL database

sql
CREATE DATABASE discipline_machine;
Configure application.properties

properties
spring.datasource.url=jdbc:postgresql://localhost:5432/discipline_machine
spring.datasource.username=your_username
spring.datasource.password=your_password
Build and run

bash
mvn clean install
mvn spring-boot:run
Test the API

bash
curl http://localhost:8080/api/auth/test
🚀 Deployment
Deployed on Render
Backend URL: https://discipline-machine-backend.onrender.com

Health Check: https://discipline-machine-backend.onrender.com/api/auth/test

Docker Deployment
bash
docker build -t discipline-machine-backend .
docker run -p 8080:8080 discipline-machine-backend
📊 Database Schema
Users Table
Column	Type	Description
id	BIGSERIAL	Primary key
email	VARCHAR(255)	Unique user email
password	VARCHAR(255)	Hashed password
name	VARCHAR(255)	User's full name
discipline_score	INTEGER	Score (0-100)
current_streak	INTEGER	Days of consistency
total_focus_hours	INTEGER	Total logged hours
Habits Table
Column	Type	Description
id	BIGSERIAL	Primary key
name	VARCHAR(255)	Habit name
completed	BOOLEAN	Today's status
streak	INTEGER	Current streak
user_email	VARCHAR(255)	Foreign key
🤝 Contributing
Contributions are welcome! Please feel free to submit a Pull Request.

📄 License
MIT License - feel free to use this project for learning and development.

🔗 Related Links
Frontend Repository: discipline-machine-frontend

Live Application: https://discipline-machine-frontend.vercel.app

API Base URL: https://discipline-machine-backend.onrender.com/api

Portfolio: https://shema-aimable-portfolio.vercel.app

👨‍💻 Author
Shema Aimable

AI Product Owner & Software Engineering Student

GitHub: @ShemaAimable

Portfolio: shema-aimable-portfolio.vercel.app

⭐ If this project helped you, please give it a star!
