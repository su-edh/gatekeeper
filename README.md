# 🛡️ Gatekeeper — Intelligent API Gateway & Analytics Platform

**Gatekeeper** is a distributed, microservices-based API Gateway engineered to manage, route, secure, and monitor API traffic at scale. Built with a decoupled three-service architecture, it separates control-plane API configuration from high-throughput request routing and real-time telemetry.

---

## 🏗️ System Architecture

Gatekeeper follows a modular microservices pattern consisting of three core services:

```text
gatekeeper/
├── services/
│   ├── api-management-service/
│   ├── analytics-service/
│   └── smart-gateway-service/
├── docs/
│   └── images/
│       └── gatekeeper-architecture.png
└── README.md
```

![Gatekeeper architecture](docs/images/gatekeeper-architecture.png)

### Core Services

1. **`api-management-service` (Control Plane)**
   * Manages API definitions, upstream service registrations, dynamic routing rules, and access policies.
   * Handles API key provisioning, authentication policies, and rate-limiting configurations.

2. **`smart-gateway-service` (Data Plane)**
   * Acts as the single entry point for incoming client traffic.
   * Performs dynamic request routing, load balancing, JWT/API key validation, and rate limiting with minimal latency overhead.
   * Emits asynchronous request/response telemetry events without blocking client responses.

3. **`analytics-service` (Observability & Telemetry)**
   * Ingests and aggregates traffic logs, latency metrics, error rates (4xx/5xx), and endpoint usage statistics.
   * Powers operational insights, traffic trend analysis, and health monitoring across registered APIs.

---

## ✨ Key Features

* **Dynamic Routing & Load Balancing:** Route incoming traffic to multiple backend microservices based on path, headers, or version without restarting the gateway.
* **Centralized Security & Rate Limiting:** Enforce authentication, authorization, and configurable request throttling at the edge.
* **Non-Blocking Observability:** Decoupled analytics pipeline captures latency, throughput, and status codes in real time.
* **Microservices Separation of Concerns:** Independent scaling of the high-traffic gateway layer (`smart-gateway-service`) from configuration (`api-management-service`) and reporting (`analytics-service`).

---

## 🛠️ Tech Stack

* **Backend Framework:** `[e.g., Java / Spring Boot / Spring Cloud Gateway]`
* **Database & Caching:** `[e.g., PostgreSQL, Redis]`
* **Messaging / Event Streaming:** `[e.g., Apache Kafka / RabbitMQ / REST]`
* **Containerization & Orchestration:** `[e.g., Docker, Docker Compose, Kubernetes]`

---

## 🚀 Getting Started

### Prerequisites
* `[e.g., JDK 17+ / Node.js 18+]`
* `[e.g., Maven / Gradle]`
* `[e.g., Docker & Docker Compose]`

### Running Locally

1. **Clone the repository**
   ```bash
   git clone https://github.com/su-edh/gatekeeper.git
   cd gatekeeper
   ```

2. **Start infrastructure dependencies** *(if using Docker)*
   ```bash
   docker-compose up -d
   ```

3. **Start the microservices**
   ```bash
   ./services/api-management-service/mvnw -f services/api-management-service/pom.xml spring-boot:run
   ./services/analytics-service/mvnw -f services/analytics-service/pom.xml spring-boot:run
   ./services/smart-gateway-service/mvnw -f services/smart-gateway-service/pom.xml spring-boot:run
   ```

4. **Test a sample route**
   ```bash
   curl -i http://localhost:8080/api/v1/health
   ```

---

## 📄 Resume Highlights (Quick Reference)

* Architected **Gatekeeper**, a distributed API Gateway comprising three decoupled microservices (`api-management-service`, `smart-gateway-service`, and `analytics-service`) for dynamic traffic routing and observability.
* Implemented edge security, rate limiting, and non-blocking telemetry collection to monitor API latency, throughput, and error rates.
