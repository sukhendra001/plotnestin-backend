# PlotNestIn – Real-Estate Plots Platform

A full-stack real-estate platform for showcasing residential plots, managing property enquiries, scheduling site visits, and administering platform content.

**Live Demo:** https://plotnestin.duckdns.org

**Frontend Repository-** GitHub Link = https://github.com/sukhendra001/plotnestin-frontend

**Backend Repository:** https://github.com/sukhendra001/plotnestin-backend

## 1. Project Overview

PlotNestIn is a microservices-based real-estate platform built using Java, Spring Boot, Spring Cloud, PostgreSQL, and React.

The platform allows users to explore real-estate projects, view property details, manage favourites, submit enquiries, and schedule site visits. It also provides an admin dashboard for managing projects, testimonials, leads, and site visits.

## 2. Key Features

- Browse real-estate projects and property images.
- User registration and login with JWT authentication.
- Role-based authorization using USER and ADMIN roles.
- Secure password hashing using BCrypt.
- Manage user favourites.
- Submit property enquiries.
- Schedule site visits.
- Admin dashboard for managing projects and testimonials.
- Admin management of leads and site visits.
- Pagination for administrative APIs.
- Input validation using Bean Validation.
- Centralized exception handling.
- Inter-service communication using OpenFeign.
- API documentation using Swagger/OpenAPI.
- Docker-based containerization and deployment.
- AWS EC2 deployment with HTTPS.

## 3. Technology Stack

| Category | Technologies |
|---|---|
| Backend | Java 21, Spring Boot |
| Microservices | Spring Cloud, Eureka, Config Server, API Gateway |
| Security | Spring Security, JWT, BCrypt |
| Database | PostgreSQL, Spring Data JPA |
| Database Migration | Flyway |
| Inter-Service Communication | OpenFeign |
| API Documentation | Swagger / OpenAPI |
| Frontend | React, Vite, JavaScript |
| Architecture | Onion Architecture |
| Containerization | Docker, Docker Compose |
| Deployment | AWS EC2, Caddy, HTTPS |

## 4. System Architecture

PlotNestIn follows a microservices architecture with separate services for authentication, project management, and lead management.

```text
                    Users / Browser
                           |
                    HTTPS / HTTP
                           |
                    Caddy Reverse Proxy
                           |
                     React Frontend
                           |
                     API Gateway
                           |
          +----------------+----------------+
          |                |                |
      Auth Service    Project Service   Lead Service
          |                |                |
          +----------------+----------------+
                           |
                       PostgreSQL

              Supporting Services:
              - Config Server
              - Eureka Discovery Server
```

### Microservices Overview

| Service | Responsibility |
|---|---|
| Config Server | Centralized configuration management |
| Eureka Server | Service registration and discovery |
| API Gateway | Central entry point and request routing |
| Auth Service | User authentication, JWT generation and authorization |
| Project Service | Projects, images, testimonials and favourites |
| Lead Service | Property enquiries and site visits |
| PostgreSQL | Relational database storage |
| React Frontend | User interface and admin dashboard |
| Caddy | Reverse proxy and HTTPS termination |

## 5. Backend Architecture

The Project Service follows Onion Architecture with the following layers:

- **Domain:** Core business entities and business rules.
- **Application:** Use cases and application services.
- **Infrastructure:** Database access and external integrations.
- **Presentation:** REST controllers and API endpoints.

The backend uses DTOs for request and response handling, Bean Validation for input validation, and centralized exception handling for consistent error responses.

Spring Security and JWT provide authentication and authorization. BCrypt is used for secure password hashing.

## 6. API Overview

The API Gateway provides a central entry point for frontend requests.

| API Route | Description |
|---|---|
| `/api/auth/**` | Authentication operations |
| `/api/projects/**` | Public project APIs |
| `/api/testimonials/**` | Testimonial APIs |
| `/api/admin/projects/**` | Admin project management |
| `/api/admin/testimonials/**` | Admin testimonial management |
| `/api/me/favorites/**` | User favourites |
| `/api/leads/**` | Enquiry and lead APIs |
| `/api/site-visits/**` | Site-visit APIs |
| `/api/me/site-visits/**` | User site visits |
| `/api/me/leads/**` | User enquiries |
| `/api/admin/leads/**` | Admin lead management |
| `/api/admin/site-visits/**` | Admin site-visit management |

Swagger/OpenAPI documentation provides detailed endpoint information, request parameters, and response schemas.

## 7. Running the Project Locally

### Prerequisites

- Java 21
- Maven
- PostgreSQL
- Docker and Docker Compose
- Node.js and npm

### Step 1: Clone the Repository

```bash
git clone https://github.com/sukhendra001/plotnestin-backend.git

cd plotnestin-backend
```

### Step 2: Configure Environment Variables

Create your local environment file:

```powershell
Copy-Item .env.example .env
```

Update the required database credentials, JWT secrets, administrator credentials, and other environment-specific values in `.env`.

Do not commit your `.env` file or production secrets to GitHub.

### Step 3: Build and Start Docker Containers

Run the following command from the backend project directory:

```bash
docker compose up -d --build
```

### Step 4: Check Container Status

```bash
docker compose ps
```

### Step 5: View Application Logs

```bash
docker compose logs -f
```

To check a specific service:

```bash
docker compose logs -f api-gateway
```

### Step 6: Stop Containers

```bash
docker compose down
```

## 8. Docker Implementation

The application is containerized using Docker and Docker Compose.

Docker Compose manages the application services, database, networking, health checks, and startup dependencies.

The deployment configuration includes:

- Separate containers for application services.
- PostgreSQL database container.
- Docker networking for service communication.
- Health checks for service readiness.
- Startup dependencies.
- Environment-based configuration.
- Production-specific Docker Compose configuration.

## 9. AWS EC2 Deployment

PlotNestIn is deployed on an AWS EC2 Ubuntu instance.

Deployment includes:

- AWS EC2 for application hosting.
- Docker and Docker Compose for running services.
- Caddy as a reverse proxy.
- HTTPS configuration with automatic SSL certificate management.
- Domain configuration using DuckDNS.
- Public access through HTTP and HTTPS.

Only the following public ports are exposed:

- **Port 80:** HTTP
- **Port 443:** HTTPS

Internal backend services and PostgreSQL are not exposed directly to the public internet.

**Live Application:** https://plotnestin.duckdns.org

## 10. Security Practices

- JWT-based authentication.
- Role-based authorization for USER and ADMIN.
- BCrypt password hashing.
- Gateway-level and service-level token validation.
- Bean Validation for incoming requests.
- Centralized exception handling.
- Environment variables for sensitive configuration.
- Restricted public access to internal services.
- HTTPS for secure communication.

## 11. Repository Structure

```text
plotnestin-backend/
│
├── auth-service/
├── project-service/
├── lead-service/
├── api-gateway/
├── config-server/
├── discovery-server/
│
├── config-repo/
├── docker-compose.yml
├── docker-compose.prod.yml
├── .env.example
│
└── README.md
```

## 12. Future Improvements

- Automated CI/CD pipeline.
- Centralized logging and monitoring.
- Improved automated integration testing.
- Performance optimization.
- Additional platform features.

## 13. Author

**Sukhendra Singh**

- GitHub: https://github.com/sukhendra001
- Project: PlotNestIn
- Live Demo: https://plotnestin.duckdns.org

