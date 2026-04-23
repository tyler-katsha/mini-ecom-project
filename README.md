Mini E-Commerce Application

A full-stack mini e-commerce application built using React, Spring Boot, and PostgreSQL.
This project focuses on building a clean product management system with a scalable full-stack architecture.

Tech Stack

Frontend: React
Backend: Spring Boot (REST API)
Database: PostgreSQL
Deployment: Render

Features
Product listing and browsing
Add / update / delete products (CRUD functionality)
RESTful API integration between frontend and backend
Persistent PostgreSQL database storage
Fully deployed full-stack application

Current Scope & Future Improvements

This project currently focuses on product management and core full-stack integration.

Planned Enhancements:

Shopping cart system (add/remove items, quantity management)
User authentication and authorization
Checkout flow simulation
UI/UX improvements for a more complete e-commerce experience
Order management system

These features will be added progressively with a focus on clean architecture and scalability.

Setup & Running Locally
Clone Repository
git clone https://github.com/your-username/mini-ecom-project.git

Backend (Spring Boot)
cd backend
./mvnw spring-boot:run

Make sure PostgreSQL is running and update:

spring.datasource.url=jdbc:postgresql://localhost:5432/your_db
spring.datasource.username=your_username
spring.datasource.password=your_password

Frontend (React)
cd frontend
npm install
npm start

Deployment

The project is deployed on Render, enabling live access to the application.
