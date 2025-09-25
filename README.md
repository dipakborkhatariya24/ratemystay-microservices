# ratemystay-microservices

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![Microservices](https://img.shields.io/badge/Architecture-Microservices-orange)
![Databases](https://img.shields.io/badge/Databases-MySQL%20%7C%20PostgreSQL%20%7C%20MongoDB-purple)

---

## 📌 Project Overview

**ratemystay-microservices** is a **Spring Boot microservices-based project** that allows users to rate hotels.  
The system is designed with scalability and separation of concerns in mind, leveraging **Eureka Service Registry** for service discovery and a **Config Server** for centralized configuration management.

- **6 Microservices**: User, Hotel, Rating, API Gateway, Service Registry, Config Server.  
- **3 Databases**: Each service uses its own database technology.  
- **Externalized Configurations**: Managed via a GitHub-based Config Server.  
- **API Documentation**: Available via Postman Collection.  

---

## ✨ Features

- Manage Users (CRUD operations).  
- Manage Hotels and Staff details.  
- Add and retrieve Ratings by hotel or user.  
- Centralized configuration using Spring Cloud Config Server.  
- Service discovery using Eureka Server.  
- API Gateway for routing and load balancing.  
- Database-per-service design with **MySQL**, **PostgreSQL**, and **MongoDB**.  

👉 [Postman Collection (Workspace Link)](https://dipakborkhatariya.postman.co/workspace/dipak-borkhatariya's-Workspace~fbce9824-c73f-4e19-8a56-7d329432a446/collection/46712572-f57d384c-f655-41ab-b174-3834c41b8cd0?action=share&source=copy-link&creator=46712572)

---

## 🏗️ Architecture

The project follows a **distributed microservices architecture**:

- **API Gateway** → Entry point for all client requests.  
- **Config Server** → Manages externalized configurations from GitHub.  
- **Service Registry (Eureka)** → Service discovery for all microservices.  
- **User Service** → Manages user data.  
- **Hotel Service** → Manages hotel details and staff.  
- **Rating Service** → Manages hotel ratings.  



---

## 📂 Project Structure

```
ratemystay-microservices/
│── ApiGateway/          # API Gateway for routing requests to backend services
│── ConfigServer/        # Centralized configuration (Spring Cloud Config)
│── HotelService/        # Manages hotel details and staff (PostgreSQL)
│── RatingService/       # Manages ratings for hotels and users (MongoDB)
│── ServiceRegistry/     # Eureka Server for service discovery
│── UserService/         # Manages user information (MySQL)
│── External Libraries/  # Dependencies and JARs
│── Scratches and Consoles/ # IDE-related files
```

### Service Responsibilities

- **ApiGateway** → Routes requests and handles cross-cutting concerns.  
- **ConfigServer** → Loads configs from [GitHub repo](https://github.com/dipakborkhatariya24/microservice-config).  
- **HotelService** → Manages hotels & staff (PostgreSQL).  
- **RatingService** → Manages ratings for hotels & users (MongoDB).  
- **ServiceRegistry** → Eureka Server for discovery.  
- **UserService** → Manages user details (MySQL).  

---

## ⚙️ Tech Stack

- **Language**: Java 17  
- **Frameworks**: Spring Boot, Spring Cloud (Eureka, Config, Gateway)  
- **Build Tool**: Maven  
- **API Testing**: Postman  

---

## 🗄️ Databases

- **User Service** → MySQL  
- **Hotel Service** → PostgreSQL  
- **Rating Service** → MongoDB  

---

## 📑 API Documentation

All API endpoints are documented and available in the Postman workspace:  
👉 [Postman Collection Link](https://dipakborkhatariya.postman.co/workspace/dipak-borkhatariya's-Workspace~fbce9824-c73f-4e19-8a56-7d329432a446/collection/46712572-f57d384c-f655-41ab-b174-3834c41b8cd0?action=share&source=copy-link&creator=46712572)

---

## 🔧 Installation

1. Clone the repository:  
   ```bash
   git clone https://github.com/dipakborkhatariya24/ratemystay-microservices.git
   cd ratemystay-microservices
   ```

2. Build the project with Maven:  
   ```bash
   mvn clean install
   ```

3. Start services in the following order:  
   1. Config Server  
   2. Service Registry (Eureka Server)  
   3. Other microservices (User, Hotel, Rating, API Gateway)  

---

## ⚙️ Configuration

- **Java Version**: 17  
- **Spring Boot**: 3.x  
- **External Config Repository**: [microservice-config](https://github.com/dipakborkhatariya24/microservice-config)  

Make sure to update `application.yml` in each service to point to the **Config Server**.

---

## 🚀 Usage

- Access services via the **API Gateway** (default port: `8084`).  
- Example endpoints:
  - `GET /users` → Fetch all users.  
  - `POST /hotels` → Create a new hotel.  
  - `GET /ratings/user/{userId}` → Fetch ratings by user.  

---

## 📬 Getting Started with Postman

You can test all APIs using the provided Postman collection.  

### Steps:
1. Open **Postman** (desktop or web).  
2. Import the collection using this link:  
   👉 [Postman Collection](https://dipakborkhatariya.postman.co/workspace/dipak-borkhatariya's-Workspace~fbce9824-c73f-4e19-8a56-7d329432a446/collection/46712572-f57d384c-f655-41ab-b174-3834c41b8cd0?action=share&source=copy-link&creator=46712572)  
3. Select the environment (if any) or configure base URL (default: `http://localhost:8084`).  
4. Run requests under each folder:
   - **User Service** → `/users`, `/users/{id}`  
   - **Hotel Service** → `/hotels`, `/hotels/{id}`  
   - **Rating Service** → `/ratings`, `/ratings/user/{userId}`, `/ratings/hotel/{hotelId}`  
   - **Gateway Service** → Verify routing works properly.  

💡 Tip: You can also run the whole collection with **Postman Runner** for automated testing.
  

---

## 📂 Repository Links

- **Main Repository**: [ratemystay-microservices](https://github.com/dipakborkhatariya24/ratemystay-microservices)  
- **Config Repository**: [microservice-config](https://github.com/dipakborkhatariya24/microservice-config)  

---
## 👨‍💻 Author

**Dipak Borkhatariya**  
📧 [dipakborkhatariya.dev@gmail.com](mailto:dipakborkhatariya.dev@gmail.com)  
🔗 [LinkedIn](https://www.linkedin.com/in/dipak-borkhatariya)  

---
