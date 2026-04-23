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

Planned Enhancements

Implement a shopping cart system with item management and dynamic quantity updates
Add user authentication and authorization for secure access control
Develop a checkout flow simulation to mimic real-world transactions
Improve UI/UX for a more polished and user-friendly e-commerce experience
Build an order management system to handle user purchases and history

These features will be introduced progressively, with a strong focus on clean architecture, maintainability, and scalability.

Planned Technologies

Docker - Containerization for consistent development and deployment environments
Microservices Architecture - Separation of concerns across independent services (e.g., user, product, order, cart)
Spring Security - Secure authentication and authorization
JWT (JSON Web Tokens) - Stateless authentication for scalable and secure APIs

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
