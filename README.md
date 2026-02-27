# Clínica App

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

Clínica App is a comprehensive full-stack management system designed for medical clinics. It provides a robust platform for managing doctors, clients, and medical appointments through a clean and intuitive interface.

## 🚀 Tech Stack

- **Backend:** Java 21, Spring Boot 3.3.4, Spring Data JPA, Spring Security
- **Frontend:** React 19, Axios, React Router
- **Database:** PostgreSQL 15
- **Infrastructure:** Docker, Docker Compose, Kubernetes (Helm, Minikube)
- **View Engine (Legacy/Internal):** Thymeleaf

## ✨ Features

- **Doctor Management (CRUD):** Complete lifecycle management for medical professionals, including specialty and CRM details.
- **Client Management (CRUD):** Manage patient records, contact information, and personal details.
- **Appointment Scheduling:** Create, update, and track medical consultations between doctors and patients.
- **Multi-platform Deployment:** Support for both Docker Compose and Kubernetes (Minikube/Helm) environments.
- **Responsive UI:** A modern web interface built with React for a seamless user experience.

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

- **Docker** and **Docker Compose**
- **Node.js** (v18 or higher recommended for local frontend development)
- **Java 21** (for local backend development)
- **Minikube**, **kubectl**, and **Helm** (optional, for Kubernetes deployment)

## ⚙️ Installation

1.  **Clone the repository:**
    ```bash
    git clone <repository-url>
    cd clinica-app
    ```

2.  **Set up the environment:**
    The project is pre-configured to work with Docker Compose. You can adjust environment variables in the `docker-compose.yml` file if needed.

## 🔐 Environment Variables

The following environment variables are used in the project (pre-configured in `docker-compose.yml`):

| Variable | Description | Component |
| :--- | :--- | :--- |
| `SPRING_DATASOURCE_URL` | JDBC URL for the PostgreSQL database | Backend |
| `SPRING_DATASOURCE_USERNAME` | Database username | Backend |
| `SPRING_DATASOURCE_PASSWORD` | Database password | Backend |
| `REACT_APP_API_URL` | Base URL for the Backend API | Frontend |
| `POSTGRES_USER` | Initial PostgreSQL user | Database |
| `POSTGRES_PASSWORD` | Initial PostgreSQL password | Database |
| `POSTGRES_DB` | Initial database name | Database |

## 🏃 Running the Project

### Using Docker Compose (Recommended)

To start the entire stack (Backend, Frontend, and Database):

```bash
docker-compose up --build
```

Access the application at: [http://localhost:3000](http://localhost:3000)

### Using Kubernetes (Minikube & Helm)

1.  **Start Minikube and enable Ingress:**
    ```bash
    minikube start
    minikube addons enable ingress
    ```

2.  **Build and load images:**
    ```bash
    chmod +x build.sh
    ./build.sh
    ```

3.  **Install with Helm:**
    ```bash
    helm install clinica-release ./clinica-chart
    ```

4.  **Access the app:**
    Map the Minikube IP to `k8s.local` in your `/etc/hosts` file and visit [http://k8s.local](http://k8s.local).

## 📂 Project Structure

```plaintext
.
├── clinica/           # Backend: Spring Boot application
├── frontend/          # Frontend: React application
├── clinica-chart/     # Kubernetes: Helm charts for deployment
├── docker-compose.yml # Docker: Orchestration for all services
├── build.sh           # Script: Build and load images to Minikube
└── README.md          # Project documentation
```

## 🔌 API Reference

### Doctors (Medicos)
- `GET /medicos` - List all doctors
- `GET /medicos/{id}` - Get doctor by ID
- `GET /medicos/especialidade/{especialidade}` - List doctors by specialty
- `POST /medicos` - Create a new doctor
- `PUT /medicos/{id}` - Update a doctor
- `DELETE /medicos/{id}` - Remove a doctor

### Clients (Clientes)
- `GET /clientes` - List all clients
- `GET /clientes/{id}` - Get client by ID
- `POST /clientes` - Create a new client
- `PUT /clientes/{id}` - Update a client
- `DELETE /clientes/{id}` - Remove a client

### Appointments (Consultas)
- `GET /consultas` - List all appointments
- `GET /consultas/paciente/{id}` - List appointments by patient
- `GET /consultas/medico/{id}` - List appointments by doctor
- `POST /consultas` - Schedule a new appointment
- `PUT /consultas/{id}` - Update an appointment
- `DELETE /consultas/{id}` - Cancel an appointment

## 🤝 Contributing

1.  Fork the Project
2.  Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3.  Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4.  Push to the Branch (`git push origin feature/AmazingFeature`)
5.  Open a Pull Request

## 📄 License

Distributed under the MIT License. See `clinica/LICENSE` for more information.
