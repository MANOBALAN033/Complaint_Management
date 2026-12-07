# Complaint Management System

A microservices-based complaint analysis system built using **Java, Spring Boot, Eureka Service Discovery, and Groq AI**.

## 1. Project Overview

The Complaint Management System is designed to help an online shopping platform analyze customer complaints automatically.

Customers submit complaint descriptions, and the AI Analysis Service processes the text and generates:

- **Category:** Identifies the type of complaint.
- **Priority:** Classifies the complaint as High, Medium, or Low.
- **Suggested Reply:** Generates a professional response for the customer support team.

The service returns the analysis in structured JSON format.

## 2. Architecture

The project currently contains two independent Spring Boot microservices.

```text
                 Client
                   |
                   | POST /api/analysis
                   v
          AI Analysis Service
               (Port 8082)
                   |
                   v
              PromptBuilder
                   |
                   v
               Groq API
                   |
                   v
            AI-generated JSON
                   |
                   v
          JSON Parsing & Validation
                   |
                   v
             Client Response


             Eureka Server
               (Port 8761)
                   ^
                   |
          Service Registration
                   |
          AI Analysis Service
```

### Microservices

**1. Service Registry**

- Built using Spring Boot and Netflix Eureka Server.
- Provides service registration and discovery.
- Runs on port `8761`.

**2. AI Analysis Service**

- Built using Spring Boot.
- Accepts customer complaints through REST APIs.
- Integrates with the Groq API for AI-powered complaint analysis.
- Parses AI-generated JSON using Jackson ObjectMapper.
- Validates generated responses using Jakarta Bean Validation.
- Registers itself with Eureka.
- Runs on port `8082`.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot | Backend development |
| Spring Cloud Netflix Eureka | Service discovery |
| REST API | Client-service communication |
| Groq API | LLM integration |
| Jackson ObjectMapper | JSON parsing |
| Jakarta Validation | Response validation |
| Maven | Dependency management |
| IntelliJ IDEA | Development environment |

## 4. API Endpoint

### Analyze Complaint

**Endpoint:** `POST /api/analysis`

**Base URL:** `http://localhost:8082`

Request:

```json
{
  "complaint": "My payment was deducted but my order was not delivered."
}
```

Example response:

```json
{
  "category": "Order Delivery Issue",
  "priority": "Medium",
  "suggestedReply": "We apologize for the inconvenience. We understand that your payment has been deducted but your order has not been delivered. Please share your order details so that we can look into this issue."
}
```

*The actual AI-generated response may vary.*

### Health Check

**Endpoint:** `GET /api/analysis/health`

Checks whether the AI Analysis Service is running.

## 5. LLM Integration Workflow

1. The client submits a complaint through the REST API.
2. The controller receives and validates the request.
3. The PromptBuilder constructs a structured prompt.
4. GroqClient sends the prompt to the Groq API.
5. The LLM generates a structured JSON response.
6. Jackson ObjectMapper converts the JSON into an AnalysisResponse DTO.
7. Jakarta Validator checks the generated response.
8. The service returns the validated response to the client.

### Prompt Engineering and Guardrails

The prompt includes instructions to:

- Generate a suitable complaint category.
- Assign High, Medium, or Low priority.
- Generate a professional customer response.
- Avoid promising refunds or replacements without authorization.
- Avoid inventing delivery dates or resolution timelines.
- Request additional information when necessary.

## 6. Exception Handling

The project includes:

- Global exception handling using `@RestControllerAdvice`.
- Custom `InvalidAIResponseException`.
- Request validation using `@Valid` and `@NotBlank`.
- AI-generated response validation.
- JSON parsing error handling.

## 7. Project Structure

```text
Complaint_Management/
│
├── service-registry/
│   ├── src/
│   ├── pom.xml
│   └── mvnw
│
├── ai-analysis-service/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/complaint/ai_analysis_service/
│   │       │       ├── client/
│   │       │       ├── controller/
│   │       │       ├── dto/
│   │       │       ├── exception/
│   │       │       ├── service/
│   │       │       └── util/
│   │       └── resources/
│   │           └── application.yaml
│   ├── pom.xml
│   └── mvnw
│
├── .gitignore
└── README.md
```

## 8. Setup and Execution

### Prerequisites

- Java 21
- Maven
- IntelliJ IDEA or another Java IDE
- Groq API key

### Step 1: Clone the Repository

```bash
git clone https://github.com/MANOBALAN033/Complaint_Management.git
```

### Step 2: Configure the API Key

Set the `GROQ_API_KEY` environment variable on your system.

Do not hardcode your API key in the source code or commit it to GitHub.

### Step 3: Start Service Registry

Run the `ServiceRegistryApplication.java` class.

Eureka Dashboard:

```text
http://localhost:8761
```

### Step 4: Start AI Analysis Service

Run the `AiAnalysisServiceApplication.java` class.

The service runs on:

```text
http://localhost:8082
```

### Step 5: Test the API

Use Postman to send a POST request:

```text
http://localhost:8082/api/analysis
```

Set the request body to JSON and provide a complaint.

## 9. Future Enhancements

- Implement retry mechanisms for temporary AI API failures.
- Add fallback handling.
- Introduce asynchronous communication between microservices.
- Add a complaint storage service using MongoDB.
- Implement centralized logging and monitoring.
- Add automated unit and integration tests.

---

**Developed as a backend microservices project using Java, Spring Boot, and Groq AI.**
