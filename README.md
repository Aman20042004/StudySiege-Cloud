# 📚 StudySiege Cloud

StudySiege Cloud is a full-stack cloud-native productivity platform consisting of an Android application and a Spring Boot backend.

## 📂 Repository Structure

```
StudySiege-Cloud/
├── android/
│   └── StudySiege/
└── backend/
```

---

# 📱 Android Application

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- MVVM Architecture
- Room Database
- DataStore
- Retrofit
- Coroutines
- Flow

### Features

- User Authentication
- Persistent Login
- Task Management
- Study Progress Tracking
- Local Offline Storage
- Cloud Synchronization

---

# ☁ Backend

## Tech Stack

- Kotlin
- Spring Boot 3.5.4
- MongoDB Atlas
- Docker
- REST APIs

### Features

- User Registration
- Login
- Logout
- JWT Authentication
- Upload APIs
- Download APIs
- Cloud Sync
- MongoDB Atlas Integration

---

# 🐳 Docker

Backend is fully containerized using Docker.

```
docker build -t studysiege-backend .
docker run -p 9090:9090 studysiege-backend
```

---

# Architecture

```
Android App
      │
      ▼
 REST APIs
      │
      ▼
Spring Boot Backend
      │
      ▼
 MongoDB Atlas
```

---

# Technologies Used

- Kotlin
- Jetpack Compose
- Spring Boot
- MongoDB Atlas
- Docker
- REST API
- Git
- GitHub

---

# Future Scope

- AI-powered Study Assistant
- Cloud Backup
- Notifications
- Analytics Dashboard
- Kubernetes Deployment
- CI/CD Pipeline

---

# Author

**Aman Dubey**

B.Tech CSE (AI & ML)

AKTU

---

## License

This project is created for educational and internship purposes.
