# FileHider - Dockerized Java Application

## Overview
This is a containerized Java-based File Encryption application built using Docker and Docker Compose with MySQL.

## Tech Stack
- Java 21
- Maven
- MySQL 8
- Docker
- Docker Compose

## Features
- User Signup/Login with OTP
- File encryption system
- MySQL-backed persistence

## How to Run

### Clone the repository
git clone https://github.com/rammishra07/Filehider_dockerized.git
cd Filehider_dockerized

### Build and run containers
docker compose up --build

### Run application interactively
docker run -it --rm --network filehider_default filehider-filehider-app

## Key Learnings
- Docker containerization
- Multi-container orchestration (Docker Compose)
- Service discovery using Docker networking
- MySQL authentication debugging
- Maven fat JAR packaging

## Issues Faced & Fixes
- Fixed localhost issue → used Docker service name
- Resolved MySQL 8 auth issue → allowPublicKeyRetrieval
- Initialized database schema manually

## Future Improvements
- Add init.sql for automatic DB setup
- Add health checks for service readiness

